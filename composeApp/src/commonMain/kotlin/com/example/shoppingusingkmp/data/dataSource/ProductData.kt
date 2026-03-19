package com.example.shoppingusingkmp.data.dataSource

import com.example.shoppingusingkmp.data.model.Product

class ProductData() {
    fun getProducts(): List<Product>{
        return listOf(
            Product("1","iPhone 15 Pro","Apple flagship smartphone",1299.0,"https://images.unsplash.com/photo-1695048133142-1a20484d2569",10,"Apple",4.8),
            Product("2","Galaxy S24 Ultra","Samsung premium phone",1199.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",15,"Samsung",4.7),
            Product("3","Pixel 8 Pro","Google AI powered phone",999.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",12,"Google",4.6),
            Product("4","OnePlus 12","Fast and smooth performance",899.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",20,"OnePlus",4.5),
            Product("5","Xiaomi 14","Flagship killer",749.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",18,"Xiaomi",4.4),
            Product("6","MacBook Air M2","Lightweight powerful laptop",1399.0,"https://images.unsplash.com/photo-1517336714731-489689fd1ca8",8,"Apple",4.9),
            Product("7","Dell XPS 13","InfinityEdge premium laptop",1299.0,"https://images.unsplash.com/photo-1496181133206-80ce9b88a853",6,"Dell",4.7),
            Product("8","HP Spectre x360","Convertible ultrabook",1249.0,"https://images.unsplash.com/photo-1587614382346-4ec70e388b28",5,"HP",4.6),
            Product("9","Asus ROG Strix","Gaming beast laptop",1599.0,"https://images.unsplash.com/photo-1603302576837-37561b2e2302",7,"Asus",4.8),
            Product("10","Lenovo Legion 5","High performance gaming",1199.0,"https://images.unsplash.com/photo-1603302576837-37561b2e2302",9,"Lenovo",4.5),
            Product("11","Sony WH-1000XM5","Noise cancelling headphones",399.0,"https://images.unsplash.com/photo-1583394838336-acd977736f90",25,"Sony",4.8),
            Product("12","AirPods Pro 2","Apple wireless earbuds",249.0,"https://images.unsplash.com/photo-1600294037681-c80b4cb5b434",30,"Apple",4.7),
            Product("13","Boat Rockerz 550","Budget wireless headphones",79.0,"https://images.unsplash.com/photo-1585386959984-a4155224a1ad",40,"Boat",4.3),
            Product("14","JBL Flip 6","Portable Bluetooth speaker",149.0,"https://images.unsplash.com/photo-1589003077984-894e133dabab",22,"JBL",4.6),
            Product("15","Marshall Emberton","Compact premium speaker",179.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",14,"Marshall",4.7),
            Product("16","Apple Watch Series 9","Smart fitness watch",499.0,"https://images.unsplash.com/photo-1516574187841-cb9cc2ca948b",11,"Apple",4.8),
            Product("17","Samsung Galaxy Watch 6","WearOS smartwatch",399.0,"https://images.unsplash.com/photo-1511735111819-9a3f7709049c",13,"Samsung",4.6),
            Product("18","Fitbit Charge 6","Advanced fitness tracker",199.0,"https://images.unsplash.com/photo-1575311373937-040b8e1fd5b6",17,"Fitbit",4.4),
            Product("19","Canon EOS R50","Mirrorless camera",899.0,"https://images.unsplash.com/photo-1516035069371-29a1b244cc32",4,"Canon",4.7),
            Product("20","GoPro Hero 12","Action camera 5.3K",499.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",10,"GoPro",4.6),
            Product("21","Canon EOS R6","Professional full-frame mirrorless camera",2499.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",6,"Canon",4.8),
            Product("22","Nikon Z6 II","High performance hybrid mirrorless camera",1999.0,"https://images.unsplash.com/photo-1516035069371-29a1b244cc32",7,"Nikon",4.7),
            Product("23","GoPro Hero 12","Waterproof action camera with stabilization",399.0,"https://images.unsplash.com/photo-1508896694512-1eade558679c",18,"GoPro",4.6),
            Product("24","DJI Mini 4 Pro","Compact drone with 4K HDR video",759.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",9,"DJI",4.7),
            Product("25","PlayStation 5","Next-gen gaming console",499.0,"https://images.unsplash.com/photo-1606813907291-d86efa9b94db",11,"Sony",4.9),
            Product("26","Xbox Series X","Powerful gaming console from Microsoft",499.0,"https://images.unsplash.com/photo-1621259182978-fbf93132d53d",13,"Microsoft",4.8),
            Product("27","Logitech MX Master 3S","Advanced wireless productivity mouse",99.0,"https://images.unsplash.com/photo-1587829741301-dc798b83add3",30,"Logitech",4.7),
            Product("28","Keychron K8","Wireless mechanical keyboard",129.0,"https://images.unsplash.com/photo-1517336714731-489689fd1ca8",21,"Keychron",4.6),
            Product("29","ASUS ROG Strix G16","High performance gaming laptop",1899.0,"https://images.unsplash.com/photo-1603302576837-37561b2e2302",5,"ASUS",4.7),
            Product("30","Acer Predator Helios 300","Powerful gaming laptop with RTX graphics",1499.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",8,"Acer",4.5),
            Product("31","LG UltraGear 27","27-inch QHD gaming monitor",499.0,"https://images.unsplash.com/photo-1587202372775-e229f172b9d7",14,"LG",4.6),
            Product("32","Samsung Odyssey G7","Curved 240Hz gaming monitor",699.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",10,"Samsung",4.7),
            Product("33","Apple AirPods Pro 2","Active noise cancelling earbuds",249.0,"https://images.unsplash.com/photo-1600294037681-c80b4cb5b434",26,"Apple",4.8),
            Product("34","Nothing Ear (2)","Transparent design wireless earbuds",149.0,"https://images.unsplash.com/photo-1625948515291-69613efd103f",24,"Nothing",4.4),
            Product("35","JBL Flip 6","Portable Bluetooth speaker",129.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",28,"JBL",4.6),
            Product("36","Marshall Emberton","Compact portable speaker with rich sound",179.0,"https://images.unsplash.com/photo-1589003077984-894e133dabab",17,"Marshall",4.7),
            Product("37","Seagate 2TB External SSD","High speed portable storage",229.0,"https://images.unsplash.com/photo-1591488320449-011701bb6704",19,"Seagate",4.6),
            Product("38","SanDisk Extreme Pro 1TB","Rugged portable SSD",199.0,"https://images.unsplash.com/photo-1587033411391-5d9e51cce126",23,"SanDisk",4.7),
            Product("39","TP-Link AX73","WiFi 6 high-speed router",189.0,"https://images.unsplash.com/photo-1606904825846-647eb07f5be2",16,"TP-Link",4.5),
            Product("40","Amazon Echo Dot 5th Gen","Smart speaker with Alexa",59.0,"https://images.unsplash.com/photo-1473968512647-3e447244af8f",35,"Amazon",4.6)
        )
    }

    fun getProducts1(): List<Product>{
        return listOf(
            Product("41","Sony WH-1000XM5","Noise cancelling wireless headphones",399.0,"https://images.unsplash.com/photo-1518444065439-e933c06ce9cd",15,"Sony",4.8),
            Product("42","Apple Watch Series 9","Advanced health smartwatch",499.0,"https://images.unsplash.com/photo-1516574187841-cb9cc2ca948b",20,"Apple",4.7),
            Product("43","Samsung Galaxy Buds 2 Pro","Premium ANC earbuds",229.0,"https://images.unsplash.com/photo-1606220838315-056192d5e927",30,"Samsung",4.6),
            Product("44","HP Pavilion 15","Powerful everyday laptop",849.0,"https://images.unsplash.com/photo-1496181133206-80ce9b88a853",10,"HP",4.4),
            Product("45","Logitech MX Master 3S","Advanced wireless mouse",129.0,"https://images.unsplash.com/photo-1587825140708-dfaf72ae4b04",40,"Logitech",4.9),
            Product("46","Dell UltraSharp 27","4K USB-C monitor",699.0,"https://images.unsplash.com/photo-1527443224154-c4a3942d3acf",12,"Dell",4.7),
            Product("47","JBL Flip 6","Portable Bluetooth speaker",149.0,"https://images.unsplash.com/photo-1589003077984-894e133dabab",50,"JBL",4.6),
            Product("48","Canon EOS R50","Mirrorless camera",979.0,"https://images.unsplash.com/photo-1516035069371-29a1b244cc32",8,"Canon",4.8),
            Product("49","Nikon D7500","DSLR camera",899.0,"https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb",6,"Nikon",4.7),
            Product("50","Apple iPad Air M1","Lightweight powerful tablet",799.0,"https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0",18,"Apple",4.8),

            Product("51","Samsung Galaxy Tab S9","Flagship Android tablet",899.0,"https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb",14,"Samsung",4.7),
            Product("52","OnePlus 12","High performance smartphone",699.0,"https://images.unsplash.com/photo-1580910051074-3eb694886505",25,"OnePlus",4.6),
            Product("53","Google Pixel 8","AI powered smartphone",799.0,"https://images.unsplash.com/photo-1598327105666-5b89351aff97",22,"Google",4.7),
            Product("54","Nothing Phone 2","Transparent design smartphone",599.0,"https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb",16,"Nothing",4.5),
            Product("55","ASUS ROG Strix G16","Gaming laptop",1599.0,"https://images.unsplash.com/photo-1603302576837-37561b2e2302",5,"ASUS",4.8),
            Product("56","Acer Predator Helios 16","High-end gaming laptop",1699.0,"https://images.unsplash.com/photo-1593642634315-48f5414c3ad9",4,"Acer",4.7),
            Product("57","MSI Katana GF66","Affordable gaming laptop",1199.0,"https://images.unsplash.com/photo-1588872657578-7efd1f1555ed",9,"MSI",4.5),
            Product("58","Corsair K95 RGB","Mechanical gaming keyboard",199.0,"https://images.unsplash.com/photo-1618384887929-16ec33fab9ef",35,"Corsair",4.8),
            Product("59","Razer DeathAdder V3","Esports gaming mouse",149.0,"https://images.unsplash.com/photo-1563297007-0686b7003af7",28,"Razer",4.7),
            Product("60","SteelSeries Arctis 7","Wireless gaming headset",179.0,"https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb",19,"SteelSeries",4.6),

            Product("61","Amazon Fire TV Stick 4K","Streaming media player",59.0,"https://images.unsplash.com/photo-1593359677879-a4bb92f829d1",45,"Amazon",4.5),
            Product("62","Mi Smart Air Fryer","Healthy cooking appliance",129.0,"https://images.unsplash.com/photo-1585238342024-78d387f4a707",32,"Xiaomi",4.4),
            Product("63","Philips Beard Trimmer","Precision grooming kit",49.0,"https://images.unsplash.com/photo-1596464716127-f2a82984de30",60,"Philips",4.3),
            Product("64","Dyson V11 Vacuum","Cordless vacuum cleaner",599.0,"https://images.unsplash.com/photo-1581578731548-c64695cc6952",11,"Dyson",4.8),
            Product("65","LG 55 OLED TV","4K smart television",1399.0,"https://images.unsplash.com/photo-1593784991095-a205069470b6",7,"LG",4.9),
            Product("66","Sony Bravia 65","Ultra HD smart TV",1499.0,"https://images.unsplash.com/photo-1601944179066-29786cb9d32a",6,"Sony",4.8),
            Product("67","Boat Rockerz 550","Wireless headphones",59.0,"https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb",55,"Boat",4.2),
            Product("68","Realme Buds Air 5","ANC true wireless earbuds",79.0,"https://images.unsplash.com/photo-1588423771073-b8903fbb85b5",48,"Realme",4.3),
            Product("69","Anker PowerCore 20000","High capacity power bank",89.0,"https://images.unsplash.com/photo-1609091839311-d5365f9ff1c5",70,"Anker",4.7),
            Product("70","Spigen Rugged Armor Case","Shockproof phone case",19.0,"https://images.unsplash.com/photo-1601597111158-2fceff292cdc",100,"Spigen",4.6),

            Product("71","Apple Magic Keyboard","Wireless keyboard",129.0,"https://images.unsplash.com/photo-1587829741301-dc798b83add3",26,"Apple",4.8),
            Product("72","Samsung T7 SSD 1TB","Portable external SSD",149.0,"https://images.unsplash.com/photo-1617471346061-5d329ab9c574",33,"Samsung",4.9),
            Product("73","WD My Passport 2TB","External hard drive",99.0,"https://images.unsplash.com/photo-1531497865144-0464ef8fb9a9",41,"Western Digital",4.6),
            Product("74","TP-Link Archer AX73","WiFi 6 router",189.0,"https://images.unsplash.com/photo-1614064641938-3bbee52942c7",17,"TP-Link",4.7),
            Product("75","Netgear Nighthawk","Gaming WiFi router",299.0,"https://images.unsplash.com/photo-1625842268584-8f3296236761",13,"Netgear",4.8),
            Product("76","Ring Video Doorbell","Smart home security",199.0,"https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb",21,"Ring",4.5),
            Product("77","Nest Thermostat","Smart temperature control",249.0,"https://images.unsplash.com/photo-1558002038-1055907df827",9,"Google",4.6),
            Product("78","Fitbit Charge 6","Fitness tracker",179.0,"https://images.unsplash.com/photo-1575311373937-040b8e1fd5b6",24,"Fitbit",4.4),
            Product("79","Garmin Forerunner 255","Running smartwatch",349.0,"https://images.unsplash.com/photo-1510017803434-a899398421b3",14,"Garmin",4.7),
            Product("80","GoPro Hero 12","Waterproof action camera",399.0,"https://images.unsplash.com/photo-1495707902641-75cac588d2e9",8,"GoPro",4.8)
        )

    }
}