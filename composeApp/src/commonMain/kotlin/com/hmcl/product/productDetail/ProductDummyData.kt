package com.hmcl.product.productDetail

import org.jetbrains.compose.resources.DrawableResource
import productpage.composeapp.generated.resources.Res
import productpage.composeapp.generated.resources.metal_maverick_image
import productpage.composeapp.generated.resources.performance1
import productpage.composeapp.generated.resources.performance2
import productpage.composeapp.generated.resources.riding1
import productpage.composeapp.generated.resources.riding2
import productpage.composeapp.generated.resources.round_headlamp_image
import productpage.composeapp.generated.resources.safety1
import productpage.composeapp.generated.resources.safety2
import productpage.composeapp.generated.resources.safety3
import productpage.composeapp.generated.resources.speedometer_image
import productpage.composeapp.generated.resources.style1
import productpage.composeapp.generated.resources.style2
import productpage.composeapp.generated.resources.style3

object ProductDummyData {

    val bikePowerDetail = listOf(
            Pair("5.9Sec", "Acceleration 0-60kmph"),
            Pair("11.4BHP", "8250 RPM Max. Power"),
            Pair("125CC", "Engine Displacement")
        )

    data class FeatureStoryData(
        val title: String,
        val images: List<Triple<DrawableResource, String, String>>
    )

    val FeatureData = listOf(
        FeatureStoryData(
            "Style",
            listOf(
                Triple(
                    Res.drawable.style1,
                    "Sleek single seat",
                    "Designed for a confident, stylish,\n and smooth ride. *Available in the\n single seat variant"
                ),
                Triple(
                    Res.drawable.style2,
                    "Sport muffler cover",
                    "make a style statement with\nsuperior design"
                ),
                Triple(
                    Res.drawable.style3,
                    "All LED setup",
                    "Incredible projector LED headlamp,\n LED tail lamp & LED winkers"
                ),

                )
        ),
        FeatureStoryData(
            "safety",
            listOf(
                Triple(
                    Res.drawable.safety1,
                    "Front disk brake",
                    "Stop in seconds with the 276mm\nfront disk brakes that'll never let\n u down"
                ),
                Triple(
                    Res.drawable.safety2,
                    "Hazard lamp",
                    "The dark doesn't stand a chance\nthanks to powerful hazard lamps"
                ),
                Triple(
                    Res.drawable.safety3,
                    "Single-channel ABS",
                    "First-in-segment ABS for greater\ncontrol"
                ),
            )
        ),
        FeatureStoryData(
            "Performance",
            listOf(
                Triple(
                    Res.drawable.performance1,
                    "Sprint-EBT engine",
                    "Increased power & tuned gear ratio\n to deliver on ride quality &\n acceleration"
                ),
                Triple(
                    Res.drawable.performance2,
                    "Fantastic mileage",
                    "Unbelievable efficiency with an\nastounding 66 km/l mileage"
                )
            )
        ),
        FeatureStoryData(
            "Riding",
            listOf(
                Triple(
                    Res.drawable.riding1,
                    "Unbeatable wide rear\ntyre",
                    "First-in-segment 120/80 section\n tyre for increased stability"
                ),
                Triple(
                    Res.drawable.riding2,
                    "Monoshock suspension",
                    "Gives you improved agility and\nenhanced comfort"
                )
            )
        ),
    )

    val PremiumFeatureData = listOf(
        FeatureStoryData(
            "Style",
            listOf(
                Triple(
                    Res.drawable.style1,
                    "Sleek single seat",
                    "Designed for a confident, stylish, and smooth ride. *Available in the single seat variant"
                ),
                Triple(
                    Res.drawable.style2,
                    "Sport muffler cover",
                    "make a style sta"
                ),
                Triple(
                    Res.drawable.style3,
                    "All LED setup",
                    "incredible projector for a confident, stylish, and smooth ride. *Available in the single seat variant"
                ),

                )
        ),
        FeatureStoryData(
            "safety",
            listOf(
                Triple(
                    Res.drawable.safety1,
                    "Sleek single seat",
                    "Designed for a confident, stylish, and smooth ride. *Available in the single seat variant"
                ),
                Triple(
                    Res.drawable.safety2,
                    "Sleek single seat",
                    "Designed for a confident, stylish, and smooth ride. *Available in the single seat variant"
                ),
                Triple(
                    Res.drawable.safety3,
                    "Sleek single seat",
                    "Designed for a confident, stylish, and smooth ride. *Available in the single seat variant"
                ),
            )
        ),
        FeatureStoryData(
            "Performance",
            listOf(
                Triple(
                    Res.drawable.performance1,
                    "Sleek single seat",
                    "Designed for a confident, stylish, and smooth ride. *Available in the single seat variant"
                ),
                Triple(
                    Res.drawable.performance2,
                    "Sleek single seat",
                    "Designed for a confident, stylish, and smooth ride. *Available in the single seat variant"
                )
            )
        ),
        FeatureStoryData(
            "Riding",
            listOf(
                Triple(
                    Res.drawable.riding1,
                    "Sleek single seat",
                    "Designed for a confident, stylish, and smooth ride. *Available in the single seat variant"
                ),
                Triple(
                    Res.drawable.riding2,
                    "Sleek single seat",
                    "Designed for a confident, stylish, and smooth ride. *Available in the single seat variant"
                )
            )
        ),
    )

    data class BikeDetails(
        val price: String = "96,425",
        val location: String = "New Delhi, Delhi",
        val terms: String = "(T&C apply)",
        val showShowRoomPrice: Boolean = true,
    )

    data class DealerShip(
        val dealerName: String,
        val dealerAddress: String,
        val dealerDistance: String,
    )

    val dealerShipData = listOf(
            DealerShip(
                dealerName = "Sehgal Autoriders",
                dealerAddress = "Near W E Highway,Malad (E),Near W E Chinchwad, 411019",
                dealerDistance = "2.4 kms"
            ),
            DealerShip(
                dealerName = "Sehgal Autoriders",
                dealerAddress = "Near W E Highway,Malad (E),Near W E Chinchwad, 411019",
                dealerDistance = "2.4 kms"
            ),
            DealerShip(
                dealerName = "Sehgal Autoriders",
                dealerAddress = "Near W E Highway,Malad (E),Near W E Chinchwad, 411019",
                dealerDistance = "2.4 kms"
            ),
            DealerShip(
                dealerName = "Sehgal Autoriders",
                dealerAddress = "Near W E Highway,Malad (E),Near W E Chinchwad, 411019",
                dealerDistance = "2.4 kms"
            )
        )

    val blogBannerData = listOf("1", "2", "3")

    val maverickBikeDetail = listOf(
            MaverickBikeDetail(
                title = "Mettle",
                discription = "Experience the\nunparalleled strength\nand durability of a\nmeticulously crafted\nmetal body",
                image = Res.drawable.metal_maverick_image,
                number = "Metal"
            ),
            MaverickBikeDetail(
                title = "Tech",
                discription = "A variety of next-\ngeneration features\nthat keep you ahead\nat every turn.",
                image = Res.drawable.round_headlamp_image,
                number = "Design"
            ),
            MaverickBikeDetail(
                title = "Digital",
                discription = "With smartphone\nintegration, Bluetooth\nconnectivity, phone\nbattery status, missed\ncall alerts, and\nmessage notifications.",
                image = Res.drawable.speedometer_image,
                number = "Speedometer"
            )
        )

    data class MaverickBikeDetail(
        val title: String = "",
        val discription: String = "",
        val image: DrawableResource = Res.drawable.metal_maverick_image,
        val number: String = "",
    )
}
