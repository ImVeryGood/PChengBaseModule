package com.sun.pclibrary.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.sun.pclibrary.databinding.ActivityRecyclerViewAnimDemoBinding
import java.util.*

/**
 * RecyclerView 动画演示页面
 * 展示添加、删除、移动、更新等动画效果
 */
class RecyclerViewAnimDemoActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityRecyclerViewAnimDemoBinding
    private lateinit var adapter: AnimDemoAdapter
    private val dataList = mutableListOf<String>()
    private var itemCounter = 1
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecyclerViewAnimDemoBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupUI()
        setupRecyclerView()
        setupClickListeners()
        initData()
    }
    
    private fun setupUI() {
        binding.toolbar.title = "RecyclerView 动画"
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
    
    private fun setupRecyclerView() {
        adapter = AnimDemoAdapter(dataList) { position ->
            binding.tvStatus.text = "点击了第 ${position + 1} 项"
        }
        
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@RecyclerViewAnimDemoActivity)
            adapter = this@RecyclerViewAnimDemoActivity.adapter
            // 使用默认 ItemAnimator（支持添加、删除、移动动画）
            itemAnimator = DefaultItemAnimator().apply {
                addDuration = 300
                removeDuration = 300
                moveDuration = 300
                changeDuration = 300
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.btnAddTop.setOnClickListener { addItem(0) }
        binding.btnAddBottom.setOnClickListener { addItem(dataList.size) }
        binding.btnRemoveTop.setOnClickListener { removeItem(0) }
        binding.btnRemoveBottom.setOnClickListener { removeItem(dataList.size - 1) }
        binding.btnMove.setOnClickListener { moveItem() }
        binding.btnUpdate.setOnClickListener { updateItem() }
        binding.btnShuffle.setOnClickListener { shuffleItems() }
        binding.btnReset.setOnClickListener { resetData() }
    }
    
    private fun initData() {
        dataList.clear()
        for (i in 1..5) {
            dataList.add("初始项目 $i")
        }
        itemCounter = 6
        adapter.notifyDataSetChanged()
        binding.tvStatus.text = "已初始化 5 个项目"
    }
    
    private fun addItem(position: Int) {
        if (dataList.isEmpty() && position > 0) {
            binding.tvStatus.text = "列表为空，添加到末尾"
            dataList.add("新项目 $itemCounter")
            adapter.notifyItemInserted(dataList.size - 1)
        } else {
            val actualPosition = position.coerceIn(0, dataList.size)
            dataList.add(actualPosition, "新项目 $itemCounter")
            adapter.notifyItemInserted(actualPosition)
            binding.recyclerView.scrollToPosition(actualPosition)
            binding.tvStatus.text = "在第 ${actualPosition + 1} 位添加了新项目"
        }
        itemCounter++
    }
    
    private fun removeItem(position: Int) {
        if (dataList.isEmpty()) {
            binding.tvStatus.text = "列表已为空"
            return
        }
        val actualPosition = position.coerceIn(0, dataList.size - 1)
        val removed = dataList.removeAt(actualPosition)
        adapter.notifyItemRemoved(actualPosition)
        binding.tvStatus.text = "已删除: $removed"
    }
    
    private fun moveItem() {
        if (dataList.size < 2) {
            binding.tvStatus.text = "至少需要 2 个项目才能移动"
            return
        }
        val from = 0
        val to = dataList.size - 1
        Collections.swap(dataList, from, to)
        adapter.notifyItemMoved(from, to)
        binding.tvStatus.text = "将第 1 项移动到末尾"
    }
    
    private fun updateItem() {
        if (dataList.isEmpty()) {
            binding.tvStatus.text = "列表为空"
            return
        }
        val position = Random().nextInt(dataList.size)
        dataList[position] = "已更新项目 ${System.currentTimeMillis() % 10000}"
        adapter.notifyItemChanged(position)
        binding.recyclerView.scrollToPosition(position)
        binding.tvStatus.text = "更新了第 ${position + 1} 项"
    }
    
    private fun shuffleItems() {
        if (dataList.size < 2) {
            binding.tvStatus.text = "至少需要 2 个项目才能打乱"
            return
        }
        Collections.shuffle(dataList)
        adapter.notifyDataSetChanged()
        binding.tvStatus.text = "已打乱所有项目"
    }
    
    private fun resetData() {
        initData()
        binding.recyclerView.scrollToPosition(0)
    }
    
    /**
     * 简单的 RecyclerView Adapter
     */
    private class AnimDemoAdapter(
        private val items: List<String>,
        private val onItemClick: (Int) -> Unit
    ) : RecyclerView.Adapter<AnimDemoAdapter.ViewHolder>() {
        
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(android.R.layout.simple_list_item_1, parent, false)
            return ViewHolder(view)
        }
        
        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            holder.bind(items[position], position)
        }
        
        override fun getItemCount(): Int = items.size
        
        inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            private val textView: TextView = itemView.findViewById(android.R.id.text1)
            
            fun bind(item: String, position: Int) {
                textView.text = "${position + 1}. $item"
                itemView.setOnClickListener { onItemClick(position) }
            }
        }
    }
}

