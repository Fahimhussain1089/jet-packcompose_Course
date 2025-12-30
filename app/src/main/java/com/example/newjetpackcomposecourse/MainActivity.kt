package com.example.newjetpackcomposecourse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

import androidx.navigation.NavHostController

import androidx.navigation.compose.rememberNavController
import com.example.ByMe.NestedNavigationDemo.navigation.SetupNavGraph2

import com.example.newjetpackcomposecourse.ui.theme.NewJetpackComposeCourseTheme


class MainActivity : ComponentActivity() {
    private lateinit var navController: NavHostController
   // private val mainViewModel: MainViewModel by viewModel() // Koin injection

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            NewJetpackComposeCourseTheme {
                navController = rememberNavController()
                SetupNavGraph2(navController=navController)
              //  SetupNavGraph(navController = navController)
            }
//            NewJetpackComposeCourseTheme {
////                MainScreen()
//
////                    Column {
////                        repeat(7) {
////                            AnimatedShimmer()
////                        }
////                    }
//                val navController = rememberNavController()
//                SetupNavGraph(navController = navController)
//                }

            }
        }


//        setContent {
////            NewJetpackComposeCourseTheme {
////
////
////
////                   AnimatedBox()
////
////
////
////
////
////
////
////
////            }
////            ResourcePreview()
////            AccessStringResource() //lecture 2
////            ColorFullText()
////            SimpleTextPreview()
////            Preview()//3 =>b
////            PreviewSelectable() //3=> c
////            FilledButtonSamplePreview()//
////            ImagePreview()
//           //ColumnExamplePreview()
////            LazyColumnExamplePreview()
//           //ModifierExamplePreview()
////            CheckBoxExample()
////            CheckExamplePreview()
////            ChipExamplePreview()
////            DialogExamplePreview()
////            ExamplePreview2()
////            ExamplePreview3()
////            ExamplePreview8()
////            ExamplePreview10()
////            ExamplePreview11()
////            ExamplePreview13()
////            ExamplePreview14()
//
//
//
//        }

}


