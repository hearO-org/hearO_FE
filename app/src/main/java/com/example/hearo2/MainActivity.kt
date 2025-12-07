package com.example.hearo2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.hearo2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // ⭐ NavHostFragment 가져오기
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        // ⭐ NavController 생성
        val navController = navHostFragment.navController

        // ⭐ BottomNavigationView와 NavController 연결
        binding.bottomNav.setupWithNavController(navController)

        // ⭐ 옵션: 재선택 시 화면 새로고침 방지 (원하면 켜고/끄기 가능)
        binding.bottomNav.setOnItemReselectedListener {
            // 아무것도 하지 않음 → 재선택해도 프래그먼트 재생성되지 않음
        }
    }
}
