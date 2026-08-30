package com.example.data

import com.example.model.TabooCard

object DefaultCardsRepository {

    val defaultCards: List<TabooCard> = listOf(
        // ==========================================
        // CATEGORY 1: College & Hostel (26 Cards)
        // ==========================================
        TabooCard(
            id = 101,
            word = "Proxy",
            category = "College & Hostel",
            bannedWords = listOf(
                "Attendance", "Roll Call", "Friend", "Sign", "Teacher",
                "Class", "Present", "Call Out", "Voice", "Register",
                "Fake", "Bunk", "Professor", "Catch", "Substitute"
            )
        ),
        TabooCard(
            id = 102,
            word = "Backlog",
            category = "College & Hostel",
            bannedWords = listOf(
                "Fail", "Exam", "KT", "Clear", "Subject",
                "Paper", "Semester", "Marks", "Re-eval", "Study",
                "Degree", "Grade", "Supplementary", "Carry", "Detained"
            )
        ),
        TabooCard(
            id = 103,
            word = "Placement",
            category = "College & Hostel",
            bannedWords = listOf(
                "Job", "Package", "Company", "Interview", "Offer",
                "Salary", "Resume", "Campus", "LPA", "Coding",
                "Round", "Selected", "TPO", "Aptitude", "Hire"
            )
        ),
        TabooCard(
            id = 104,
            word = "Warden",
            category = "College & Hostel",
            bannedWords = listOf(
                "Hostel", "Gate Pass", "Night", "Room", "Fine",
                "Curfew", "Check", "Permission", "Strict", "In-time",
                "Entry", "Raid", "Rules", "Signature", "Discipline"
            )
        ),
        TabooCard(
            id = 105,
            word = "Canteen",
            category = "College & Hostel",
            bannedWords = listOf(
                "Food", "Chai", "Samosa", "Break", "Hangout",
                "Snacks", "Bill", "Lunch", "Adda", "Coffee",
                "Table", "Treat", "Corner", "Menu", "Eat"
            )
        ),
        TabooCard(
            id = 106,
            word = "Viva",
            category = "College & Hostel",
            bannedWords = listOf(
                "Oral", "External", "Questions", "Lab", "Marks",
                "Answer", "Professor", "Nervous", "Project", "Explain",
                "Diagram", "Code", "Blank", "Evaluation", "Examiner"
            )
        ),
        TabooCard(
            id = 107,
            word = "Bunking",
            category = "College & Hostel",
            bannedWords = listOf(
                "Class", "Skip", "Lecture", "Mass", "Attendance",
                "Out", "Mall", "Movie", "Gate", "Leave",
                "Miss", "Proxy", "Escape", "Free", "Period"
            )
        ),
        TabooCard(
            id = 108,
            word = "Assignment",
            category = "College & Hostel",
            bannedWords = listOf(
                "Copy", "Submit", "Deadline", "Homework", "File",
                "Write", "Handwriting", "Pages", "PDF", "Questions",
                "Submission", "Late", "Marks", "Plagiarism", "Lab"
            )
        ),
        TabooCard(
            id = 109,
            word = "Fresher",
            category = "College & Hostel",
            bannedWords = listOf(
                "First Year", "Party", "Junior", "Senior", "Welcome",
                "College", "New", "Intro", "Ragging", "Hostel",
                "Mr Fresher", "Title", "Dress", "Dance", "Crown"
            )
        ),
        TabooCard(
            id = 110,
            word = "Class Representative (CR)",
            category = "College & Hostel",
            bannedWords = listOf(
                "Leader", "Cancel", "Inform", "Professor", "Group",
                "WhatsApp", "Notice", "Elected", "Class", "Message",
                "Schedule", "Attendance", "Teacher", "Holiday", "Announce"
            )
        ),
        TabooCard(
            id = 111,
            word = "Notes",
            category = "College & Hostel",
            bannedWords = listOf(
                "PDF", "Photocopy", "Topper", "Exam", "Share",
                "Handwritten", "Study", "Xerox", "Night Before", "Syllabus",
                "Drive", "Pages", "Book", "Module", "Group"
            )
        ),
        TabooCard(
            id = 112,
            word = "Attendance",
            category = "College & Hostel",
            bannedWords = listOf(
                "75 Percent", "Shortage", "Detain", "Class", "Medical",
                "Portal", "Percentage", "Present", "Absent", "Teacher",
                "De-barred", "Register", "Criteria", "Biometric", "Defaulter"
            )
        ),
        TabooCard(
            id = 113,
            word = "Lab Journal",
            category = "College & Hostel",
            bannedWords = listOf(
                "Experiment", "Write", "Sign", "Diagram", "Observation",
                "Practical", "File", "Readings", "Calculation", "Graph",
                "Submission", "Checked", "Red Pen", "Viva", "Code"
            )
        ),
        TabooCard(
            id = 114,
            word = "Library",
            category = "College & Hostel",
            bannedWords = listOf(
                "Books", "Silence", "Card", "Study", "AC",
                "Quiet", "Librarian", "Issue", "Return", "Fine",
                "Reading Room", "Wi-Fi", "Shelves", "Borrow", "Tables"
            )
        ),
        TabooCard(
            id = 115,
            word = "Semester",
            category = "College & Hostel",
            bannedWords = listOf(
                "6 Months", "Exams", "CGPA", "Year", "Results",
                "Odd", "Even", "Midsem", "Endsem", "Break",
                "Credits", "Grades", "Syllabus", "Degree", "Pass"
            )
        ),
        TabooCard(
            id = 116,
            word = "Maggi at 2 AM",
            category = "College & Hostel",
            bannedWords = listOf(
                "Kettle", "Noodles", "Midnight", "Room", "Hunger",
                "Hostel", "Boil", "Masala", "Electric", "Secret",
                "Night", "Snack", "Water", "Bowl", "Craving"
            )
        ),
        TabooCard(
            id = 117,
            word = "Roommate",
            category = "College & Hostel",
            bannedWords = listOf(
                "Hostel", "Sleep", "Mess", "Clothes", "Share",
                "Bed", "Room", "Snore", "Light", "Friend",
                "Partner", "Clean", "Fight", "Door", "Key"
            )
        ),
        TabooCard(
            id = 118,
            word = "Nightout",
            category = "College & Hostel",
            bannedWords = listOf(
                "Hostel", "Outside", "Party", "Study", "Morning",
                "Chai", "Dhaba", "Friends", "Awake", "Sleepless",
                "Gate Pass", "Bike", "Drive", "Late", "Sunrise"
            )
        ),
        TabooCard(
            id = 119,
            word = "Cheat Sheet",
            category = "College & Hostel",
            bannedWords = listOf(
                "Slip", "Exam", "Copy", "Pocket", "Catch",
                "Chit", "Writing", "Paper", "Micro", "Hide",
                "Cheating", "Flying Squad", "Desk", "Formula", "Fear"
            )
        ),
        TabooCard(
            id = 120,
            word = "Gate Pass",
            category = "College & Hostel",
            bannedWords = listOf(
                "Outing", "Hostel", "Security", "Register", "Permission",
                "Warden", "Sign", "Exit", "In-time", "Guard",
                "Slip", "Parent Call", "Night", "Entry", "Stamp"
            )
        ),
        TabooCard(
            id = 121,
            word = "Mass Bunk",
            category = "College & Hostel",
            bannedWords = listOf(
                "Everyone", "Cancel", "Union", "Class", "Professor",
                "Together", "Empty", "Classroom", "Agreement", "Vote",
                "WhatsApp", "Traitor", "Unanimous", "Cinema", "Plan"
            )
        ),
        TabooCard(
            id = 122,
            word = "Topper",
            category = "College & Hostel",
            bannedWords = listOf(
                "First Rank", "CGPA", "Front Bench", "Study", "10 Pointer",
                "Marks", "Doubt", "Answers", "Professor's Pet", "Scholarship",
                "Books", "A+", "Notes", "Library", "Gold Medal"
            )
        ),
        TabooCard(
            id = 123,
            word = "Backbencher",
            category = "College & Hostel",
            bannedWords = listOf(
                "Last Row", "Sleep", "Noise", "Fun", "Masti",
                "Laugh", "Corner", "Bench", "Hide", "Phones",
                "Friends", "Sarcasm", "Group", "Class", "Throw"
            )
        ),
        TabooCard(
            id = 124,
            word = "Internship",
            category = "College & Hostel",
            bannedWords = listOf(
                "Stipend", "Summer", "Certificate", "Work", "Resume",
                "Company", "Experience", "Manager", "Office", "Letter",
                "Offer", "Tasks", "LinkedIn", "WFH", "Unpaid"
            )
        ),
        TabooCard(
            id = 125,
            word = "College Fest",
            category = "College & Hostel",
            bannedWords = listOf(
                "Concert", "Cultural", "Dance", "Celebrity", "Sponsors",
                "Pass", "Night", "Crowd", "Annual", "Stage",
                "DJ", "Stall", "Volunteer", "Event", "Sing"
            )
        ),
        TabooCard(
            id = 126,
            word = "Hostel Mess",
            category = "College & Hostel",
            bannedWords = listOf(
                "Food", "Dal Water", "Tiffin", "Roti", "Sunday Special",
                "Plate", "Eat", "Taste", "Menu", "Cook",
                "Chicken", "Paneer", "Line", "Coupon", "Complain"
            )
        ),

        // ==========================================
        // CATEGORY 2: Movies & Pop Culture (26 Cards)
        // ==========================================
        TabooCard(
            id = 201,
            word = "Mirzapur",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Kaleen Bhaiya", "Guddu", "Tripathi", "Amazon Prime", "Katta",
                "Munna", "Web Series", " कालीन", "Guns", "Purvanchal",
                "Bahubali", "Season", "Dialogue", "Akhandanand", "Crime"
            )
        ),
        TabooCard(
            id = 202,
            word = "3 Idiots",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Rancho", "Virus", "Engineering", "Aamir Khan", "Silencer",
                "All Is Well", "Farhan", "Raju", "Boman Irani", "College",
                "Invention", "Machine", "Suhaas", "Speech", "Chatur"
            )
        ),
        TabooCard(
            id = 203,
            word = "Bigg Boss",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Salman Khan", "House", "Fight", "Elimination", "Colors TV",
                "Nomination", "Weekend Ka Vaar", "Contestants", "Captain", "Reality Show",
                "Camera", "Voting", "Drama", "Shouting", "Winner"
            )
        ),
        TabooCard(
            id = 204,
            word = "Gangs of Wasseypur",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Sardar Khan", "Anurag Kashyap", "Faizal", "Badla", "Coal",
                "Definite", "Dhanbad", "Dialogue", "Ramadhir", "Cinema",
                "Nawazuddin", "Manoj Bajpayee", "Perpendicular", "Gun", "Revenge"
            )
        ),
        TabooCard(
            id = 205,
            word = "Baahubali",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Kattappa", "Killed", "Prabhas", "Mahishmati", "Rajamouli",
                "Bhallaladeva", "Waterfall", "Sword", "Statue", "Sivagami",
                "Why", "Empire", "Crown", "Part 2", "Blockbuster"
            )
        ),
        TabooCard(
            id = 206,
            word = "Pushpa",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Jhukega Nahi", "Allu Arjun", "Sandalwood", "Beard", "Srivalli",
                "Red Sanders", "Smuggling", "Flower", "Fire", "Oo Antava",
                "Step", "Lorry", "Forest", "Rashmika", "Style"
            )
        ),
        TabooCard(
            id = 207,
            word = "KGF",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Rocky Bhai", "Gold Mines", "Yash", "Mother", "Monster",
                "Prashanth Neel", "Narachi", "Hammer", "Suit", "Beard",
                "Chapter 2", "Adheera", "Kolar", "Violence", "Salambha"
            )
        ),
        TabooCard(
            id = 208,
            word = "Memes",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Viral", "Template", "Funny", "Instagram", "Reddit",
                "Reels", "Share", "Caption", "Laugh", "Trend",
                "Twitter", "Dank", "Troll", "Post", "Relatable"
            )
        ),
        TabooCard(
            id = 209,
            word = "Bollywood",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Hindi", "Cinema", "Mumbai", "Hero", "Dance Song",
                "Actors", "Films", "Box Office", "Industry", "Nepotism",
                "Star", "Screenplay", "Director", "Drama", "Romance"
            )
        ),
        TabooCard(
            id = 210,
            word = "Auto-tune",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Singer", "Voice", "Music", "Pitch", "Effect",
                "Robot", "Correction", "Song", "Studio", "Mic",
                "Sound", "Vocal", "Filter", "Electronic", "Fake"
            )
        ),
        TabooCard(
            id = 211,
            word = "Trailer",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Teaser", "YouTube", "Release", "Preview", "Movie",
                "Clip", "Promo", "Views", "Hype", "Launch",
                "Duration", "Seconds", "Countdown", "Starring", "Coming Soon"
            )
        ),
        TabooCard(
            id = 212,
            word = "Spoilers",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Climax", "Ending", "Reveal", "Ruin", "Plot",
                "Tell", "Secret", "Death", "Twist", "Friend",
                "Watch", "Ahead", "Suspense", "Surprise", "Story"
            )
        ),
        TabooCard(
            id = 213,
            word = "Shah Rukh Khan",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "King Khan", "SRK", "Mannat", "Arms Open", "Pathaan",
                "Jawan", "DDLJ", "Gauri", "Bollywood", "Badshah",
                "Pose", "Romantic", "Actor", "Dimple", "K-K-K-Kiran"
            )
        ),
        TabooCard(
            id = 214,
            word = "Marvel (MCU)",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Iron Man", "Avengers", "Thanos", "Captain America", "Snap",
                "Spider-Man", "Thor", "Disney", "Comics", "Infinity Stones",
                "Hulk", "Superheroes", "Endgame", "Stan Lee", "Multiverse"
            )
        ),
        TabooCard(
            id = 215,
            word = "Anime",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Japan", "Naruto", "Dragon Ball", "Otaku", "Manga",
                "One Piece", "Goku", "Animation", "Sub", "Dub",
                "Attack on Titan", "Episode", "Shonen", "Cosplay", "Waifu"
            )
        ),
        TabooCard(
            id = 216,
            word = "Panchayat",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Sachiv Ji", "Phulera", "Pradhan", "Jeetu Bhaiya", "Amazon",
                "Vikas", "Prahlad", "Lauki", "Office", "Village",
                "Chai", "Gram", "Banrakas", "Secretary", "Series"
            )
        ),
        TabooCard(
            id = 217,
            word = "Tarak Mehta",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Jethalal", "Gokuldham", "Daya", "Babita", "Tapu Sena",
                "Champaklal", "Garba", "SAB TV", "Society", "Popatlal",
                "Bhide", "Chachaji", "Nattu Kaka", "Comedy", "Show"
            )
        ),
        TabooCard(
            id = 218,
            word = "Karan Johar",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Koffee", "Dharma", "Nepotism", "Director", "Hamper",
                "Couch", "Alia Bhatt", "Rapid Fire", "Bollywood", "Host",
                "Movies", "Producer", "Gossip", "Show", "Glamour"
            )
        ),
        TabooCard(
            id = 219,
            word = "Sacred Games",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Gaitonde", "Sartaj", "Netflix", "Aham Brahmasmi", "25 Din",
                "Nawazuddin", "Saif Ali Khan", "Guruji", "Mumbai", "Nuclear",
                "Series", "Anurag", "Kashyap", "Crime", "Bunk"
            )
        ),
        TabooCard(
            id = 220,
            word = "Cricket World Cup",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "India", "Trophy", "Virat Kohli", "Rohit", "Match",
                "Final", "Overs", "Pitch", "Crowd", "Dhoni",
                "Wicket", "Six", "Stadium", "BCCI", "November 19"
            )
        ),
        TabooCard(
            id = 221,
            word = "Podcast",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Mic", "Host", "Spotify", "YouTube", "Headphones",
                "Interview", "Audio", "Guest", "Talk", "BeerBiceps",
                "Episodes", "Listen", "Conversation", "Yeti", "Alien"
            )
        ),
        TabooCard(
            id = 222,
            word = "Binge Watch",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Netflix", "Series", "All Night", "Episodes", "Next Episode",
                "Screen", "Popcorn", "Bed", "Finish", "Sleep",
                "Season", "Continuous", "Stream", "Show", "Marathon"
            )
        ),
        TabooCard(
            id = 223,
            word = "Arijit Singh",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Sad Songs", "Tum Hi Ho", "Singer", "Guitar", "Heartbreak",
                "Voice", "Concert", "Emotion", "Melody", "Bollywood",
                "Channa Mereya", "Soulful", "Mic", "Music", "Crying"
            )
        ),
        TabooCard(
            id = 224,
            word = "Vlog",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Camera", "YouTube", "Daily", "Guys Welcome", "Flying Beast",
                "Video", "Subscriber", "Thumbnail", "Lifestyle", "Content",
                "Sourav Joshi", "Trip", "Record", "Viewers", "Like Share"
            )
        ),
        TabooCard(
            id = 225,
            word = "Paparazzi",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Airport", "Camera", "Celebrities", "Viral Bhayani", "Photos",
                "Shouting", "Spot", "Gym", "Stars", "Look Here",
                "Mumbai", "Flash", "Video", "Media", "Glamour"
            )
        ),
        TabooCard(
            id = 226,
            word = "Reality Show",
            category = "Movies & Pop Culture",
            bannedWords = listOf(
                "Judges", "Drama", "Auditions", "Roadies", "Splitsvilla",
                "Crying Story", "Golden Buzzer", "Stage", "Vote", "Contestants",
                "Host", "Screen", "Fight", "Scripted", "Eliminated"
            )
        ),

        // ==========================================
        // CATEGORY 3: Tech & Brands (26 Cards)
        // ==========================================
        TabooCard(
            id = 301,
            word = "ChatGPT",
            category = "Tech & Brands",
            bannedWords = listOf(
                "OpenAI", "AI", "Bot", "Prompt", "Write Code",
                "Answer", "Assignment", "Essay", "GPT-4", "Generate",
                "Language Model", "Robot", "Sam Altman", "Smart", "Query"
            )
        ),
        TabooCard(
            id = 302,
            word = "Instagram Reels",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Scroll", "Shorts", "Trending Audio", "Views", "Algorithm",
                "Video", "Double Tap", "Like", "Filter", "Dance",
                "TikTok", "Addiction", "Hours", "Feed", "Share"
            )
        ),
        TabooCard(
            id = 303,
            word = "Zomato",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Food Delivery", "Swiggy", "Delivery Boy", "Order", "Notification",
                "Restaurant", "Biryani", "Discount", "Gold", "Rider",
                "Deepinder Goyal", "App", "Map", "Tracking", "Coupon"
            )
        ),
        TabooCard(
            id = 304,
            word = "UPI / Google Pay",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Scanner", "QR Code", "Pin", "Money", "Payment",
                "Paytm", "Bank", "Transfer", "PhonePe", "Cash",
                "Chaiwala", "Soundbox", "Send", "Instant", "Transaction"
            )
        ),
        TabooCard(
            id = 305,
            word = "Blinkit / Zepto",
            category = "Tech & Brands",
            bannedWords = listOf(
                "10 Minutes", "Grocery", "Quick Commerce", "Delivery", "Dark Store",
                "Milk", "Bread", "Instant", "Order", "Rider",
                "Bag", "Fast", "App", "Snacks", "Late Night"
            )
        ),
        TabooCard(
            id = 306,
            word = "iPhone",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Apple", "Kidney", "Camera", "Dynamic Island", "iOS",
                "Steve Jobs", "Expensive", "Pro Max", "Siri", "Charging Cable",
                "Mirror Selfie", "EMI", "Phone", "FaceID", "Lightning"
            )
        ),
        TabooCard(
            id = 307,
            word = "LinkedIn",
            category = "Tech & Brands",
            bannedWords = listOf(
                "I am thrilled to announce", "Job", "Connection", "Hiring", "Post",
                "Corporate", "Resume", "Network", "Agree?", "Promotion",
                "Congratulate", "Certificate", "HR", "Internship", "Profile"
            )
        ),
        TabooCard(
            id = 308,
            word = "Stack Overflow",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Error", "Copy Paste", "Coding", "Answer", "Duplicate",
                "Bug", "Developer", "Upvote", "Question", "Exception",
                "Python", "Java", "Solution", "Thread", "Closed"
            )
        ),
        TabooCard(
            id = 309,
            word = "GitHub",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Commit", "Push", "Repository", "Pull Request", "Merge Conflict",
                "Git", "Green Dots", "Octocat", "Branch", "Open Source",
                "Code", "Clone", "Master", "Fork", "Hosting"
            )
        ),
        TabooCard(
            id = 310,
            word = "Netflix",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Chill", "Password Sharing", "Stream", "Subscription", "Tudum",
                "Shows", "Movies", "Monthly", "Red Logo", "Series",
                "Account", "Watch", "TV", "Profile", "Original"
            )
        ),
        TabooCard(
            id = 311,
            word = "Spotify",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Playlist", "Music", "Wrapped", "Podcast", "Ads",
                "Premium", "Songs", "Listen", "Artist", "Headphones",
                "Green Logo", "Shuffle", "Track", "Audio", "Offline"
            )
        ),
        TabooCard(
            id = 312,
            word = "Work From Home (WFH)",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Zoom", "Pyjamas", "Mute", "Camera Off", "Office",
                "Bed", "Laptop", "Remote", "Commute", "Mic",
                "Am I audible", "Call", "Home", "Wifi", "Meeting"
            )
        ),
        TabooCard(
            id = 313,
            word = "Uber / Ola",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Cab", "Auto", "Driver", "Cancellation", "Surge",
                "Ride", "OTP", "Location", "Destination", "Taxi",
                "Booking", "Kahan Jana Hai", "Cash", "Route", "Map"
            )
        ),
        TabooCard(
            id = 314,
            word = "Startup",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Founder", "Funding", "Unicorn", "Pitch Deck", "Investor",
                "Equity", "VC", "Valuation", "Burn Rate", "CEO",
                "Disrupt", "Scale", "Seed Round", "Coffee", "Bangalore"
            )
        ),
        TabooCard(
            id = 315,
            word = "Bug / Debugging",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Error", "Crash", "Code", "Fix", "Breakpoint",
                "Feature", "Logs", "Compiler", "Console", "Syntax",
                "Tester", "Run", "Problem", "Code Review", "Glitch"
            )
        ),
        TabooCard(
            id = 316,
            word = "Incognito Mode",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Browser", "Chrome", "History", "Private", "Spy Hat",
                "Ctrl Shift N", "Secret", "Tab", "Search", "Delete",
                "Glasses", "Anonymous", "Cookies", "Clear", "Night"
            )
        ),
        TabooCard(
            id = 317,
            word = "Bluetooth",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Connect", "Pair", "Earbuds", "Wireless", "Speaker",
                "Device", "TWS", "Range", "Turn On", "Headphones",
                "Search", "Signal", "Audio", "Blue Icon", "Disconnect"
            )
        ),
        TabooCard(
            id = 318,
            word = "Wi-Fi Hotspot",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Data", "Tethering", "Password", "Connect", "Friend",
                "1.5 GB", "Mobile", "Share", "Internet", "Network",
                "Exhausted", "Speed", "Turn On", "Limit", "Recharge"
            )
        ),
        TabooCard(
            id = 319,
            word = "Power Bank",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Charging", "Battery", "Portable", "USB Cable", "Low Percent",
                "Dead Phone", "Capacity", "mAh", "Plug", "Heavy",
                "Trip", "Backpack", "Brick", "Charge", "Output"
            )
        ),
        TabooCard(
            id = 320,
            word = "Two-Factor Auth (2FA / OTP)",
            category = "Tech & Brands",
            bannedWords = listOf(
                "SMS", "Security", "Code", "6 Digits", "Verify",
                "Login", "Password", "Phone", "Bank", "Authenticator",
                "Expires", "Resend", "Message", "Protection", "Confirm"
            )
        ),
        TabooCard(
            id = 321,
            word = "Amazon Prime",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Delivery", "Shopping", "One Day", "Subscription", "Jeff Bezos",
                "Video", "Music", "Discount", "Package", "Order",
                "Sale", "Cart", "Box", "Annual", "Fast"
            )
        ),
        TabooCard(
            id = 322,
            word = "AirPods / Earbuds",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Case", "Ears", "Lost", "Wireless", "TWS",
                "ANC", "Music", "Noise Cancellation", "Charging", "Stem",
                "Apple", "Pod", "Fall Out", "Bluetooth", "Small"
            )
        ),
        TabooCard(
            id = 323,
            word = "Influencer",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Followers", "Brand Deal", "Instagram", "Collab", "Swipe Up",
                "Creator", "Story", "DM for PR", "Ring Light", "Vlog",
                "Sponsorship", "Post", "Engagement", "Viral", "Likes"
            )
        ),
        TabooCard(
            id = 324,
            word = "Dual SIM",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Jio", "Airtel", "Two Numbers", "Slot", "Calling",
                "Data Card", "Network", "Card", "Tray", "Recharge",
                "Roaming", "Phone", "Switch", "Primary", "Secondary"
            )
        ),
        TabooCard(
            id = 325,
            word = "Dark Mode",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Black", "Theme", "Eyes", "Night", "Light Theme",
                "Battery", "OLED", "Screen", "White Text", "Settings",
                "Toggle", "Bright", "Display", "Glance", "Invert"
            )
        ),
        TabooCard(
            id = 326,
            word = "Bangalore",
            category = "Tech & Brands",
            bannedWords = listOf(
                "Silk Board", "Traffic", "IT Capital", "Techies", "Weather",
                "Filter Coffee", "Indiranagar", "Koramangala", "Startups", "Metro",
                "Auto Meter", "Cab", "Rent", "Engineers", "Silicon Valley"
            )
        ),

        // ==========================================
        // CATEGORY 4: Food & Desi Life (26 Cards)
        // ==========================================
        TabooCard(
            id = 401,
            word = "Pani Puri / Golgappa",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Teekha", "Meetha", "Sukha Puri", "Water", "Potato",
                "Puchka", "Chutney", "Stall", "Street Food", "Crunchy",
                "Plate", "Bhaiya", "Round", "Eat", "Spicy"
            )
        ),
        TabooCard(
            id = 402,
            word = "Biryani",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Hyderabadi", "Dum", "Rice", "Raita", "Elaichi in Mouth",
                "Chicken", "Mutton", "Veg Biryani Pulao", "Pot", "Spices",
                "Handi", "Saffron", "Piece", "Flavour", "Aroma"
            )
        ),
        TabooCard(
            id = 403,
            word = "Chai Tapri",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Cutting", "Ginger", "Sutta", "Kulhad", "Glass",
                "Tea", "Biscuit", "Roadside", "Morning", "Sugar",
                "Stall", "Break", "Friends", "Adda", "Boil"
            )
        ),
        TabooCard(
            id = 404,
            word = "Samosa",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Aloo", "Triangle", "Fried", "Green Chutney", "Street Food",
                "Crispy", "Maida", "Corner", "Snack", "Halwai",
                "Hot", "Oil", "Plate", "Chaat", "Ketchup"
            )
        ),
        TabooCard(
            id = 405,
            word = "Mithai Box",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Soan Papdi", "Diwali", "Kaju Katli", "Gift", "Gulab Jamun",
                "Pass Around", "Halwai", "Sweet", "Silver Foil", "Sugar",
                "Festival", "Relatives", "Laddoo", "Rasgulla", "Box"
            )
        ),
        TabooCard(
            id = 406,
            word = "Momos",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Red Chutney", "Steamed", "Fried", "Mayonnaise", "Stall",
                "Tibetan", "Spicy", "Veg", "Chicken", "Paneer",
                "Street Food", "Delhi", "Bhaiya", "Plate", "Dumpling"
            )
        ),
        TabooCard(
            id = 407,
            word = "Bargaining",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Sabzi Mandi", "Sarojini", "Discount", "Bhaiya Kam Karo", "Mom",
                "Free Dhaniya", "Price", "Shopkeeper", "Market", "Walking Away",
                "Cheaper", "Fixed Rate", "Negotiate", "Suit", "Loot"
            )
        ),
        TabooCard(
            id = 408,
            word = "Indian Wedding (Shaadi)",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Barat", "Dulha", "Free Food Stall", "Naggin Dance", "Photo Booth",
                "Pandit", "Saat Phere", "Lehenga", "Sherwani", "Relatives",
                "Band", "Gold", "Reception", "Paneer", "Dahej"
            )
        ),
        TabooCard(
            id = 409,
            word = "Dosa",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Masala", "Sambar", "Coconut Chutney", "Crispy", "South Indian",
                "Tawa", "Butter", "Paper Dosa", "Potato", "Batter",
                "Breakfast", "Filter Coffee", "Idli", "Roll", "Restaurant"
            )
        ),
        TabooCard(
            id = 410,
            word = "Pressure Cooker",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Whistle", "Seeti", "Dal", "Kitchen", "Steam",
                "Lid", "Gasket", "Stove", "Gas", "Mom Count",
                "Rice", "Boil", "Sound", "Hawkins", "Prestige"
            )
        ),
        TabooCard(
            id = 411,
            word = "Tupperware Dabba",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Lost Box", "School Tiffin", "Mom Anger", "Plastic", "Lunch",
                "Leftovers", "Kitchen", "Lid", "Color", "Snacks",
                "Fridge", "Office", "Pack", "Wash", "Return"
            )
        ),
        TabooCard(
            id = 412,
            word = "Dhabba",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Highway", "Truck", "Butter Roti", "Charpai / Khat", "Dal Makhani",
                "Lassi", "Road Trip", "Onion Lemon", "Night", "Food",
                "Tandoor", "Paneer", "Driver", "Outdoor", "Paneer Tikka"
            )
        ),
        TabooCard(
            id = 413,
            word = "Gulab Jamun",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Hot Sweet", "Chashni", "Sugar Syrup", "Brown Ball", "Wedding Sweet",
                "Ice Cream Pair", "Khoya", "Kala Jamun", "Dessert", "Bowl",
                "Round", "Sweet", "Eat", "Melt", "Delicious"
            )
        ),
        TabooCard(
            id = 414,
            word = "Soan Papdi",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Diwali Gift", "Regift", "Sweet", "Flaky", "Box",
                "Besan", "Nobody Eats", "Cycle", "Passed Around", "Yellow",
                "Square", "Dry", "Relatives", "Festival", "Haldiram"
            )
        ),
        TabooCard(
            id = 415,
            word = "Kaju Katli",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Diamond Shape", "Cashew", "Silver Vark", "Favorite Sweet", "Expensive",
                "Mithai", "Box", "Diwali", "Eat", "Kaju",
                "Sugar", "Soft", "Rich", "First Finish", "Halwai"
            )
        ),
        TabooCard(
            id = 416,
            word = "Street Vendor (Thela)",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Bhaiya", "Cart", "Wheels", "Sabzi", "Fruit",
                "Bargain", "Roadside", "Weighing Scale", "Corner", "Shouting",
                "Fresh", "Market", "Cash", "Basket", "Morning"
            )
        ),
        TabooCard(
            id = 417,
            word = "Lassi",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Curd", "Dahi", "Malai Top", "Tall Glass", "Punjab",
                "Sweet", "Drink", "Summer", "Froth", "Thick",
                "Earthen Cup", "Kulhad", "Mango", "Butter", "Cold"
            )
        ),
        TabooCard(
            id = 418,
            word = "Paratha",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Aloo", "Makkhan / Butter", "Curd", "Pickle / Achaar", "Breakfast",
                "Paneer", "Gobi", "Stuffed", "Tawa", "Hot",
                "Desi Ghee", "Square", "Round", "Eat", "Plate"
            )
        ),
        TabooCard(
            id = 419,
            word = "Dhaniya / Pudina",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Free", "Chutney", "Garnish", "Sabzi", "Green Leaves",
                "Coriander", "Mint", "Mom Ask", "Bag", "Aroma",
                "Top", "Sprinkle", "Market", "Fresh", "Taste"
            )
        ),
        TabooCard(
            id = 420,
            word = "Auto Meter",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Half Return", "Meter Se Chalo", "Rickshaw", "Driver", "Refuse",
                "Fare", "Double", "Night Charge", "Rigged", "Rate",
                "Traffic", "Speed", "Kilometer", "Fight", "Ride"
            )
        ),
        TabooCard(
            id = 421,
            word = "Sharma Ji Ka Beta",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Comparison", "Topper", "Parents", "Taunt", "Marks",
                "IIT", "Neighbor", "Perfect", "Relative", "Study",
                "Job", "Success", "Son", "Look At Him", "Rank"
            )
        ),
        TabooCard(
            id = 422,
            word = "Nazar (Evil Eye)",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Nimbu Mirchi", "Kala Teeka", "Mom", "Bad Luck", "Ward Off",
                "Salt Throw", "Look", "Jealousy", "Protection", "Black Thread",
                "Car Front", "Baby", "Curse", "Superstition", "Belief"
            )
        ),
        TabooCard(
            id = 423,
            word = "Relatives (Rishtedaar)",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Marks", "Salary", "Shaadi Kab Hai", "WhatsApp Good Morning", "500 Rupee Note",
                "Aunty", "Uncle", "Advice", "Visit", "Call",
                "Questions", "Family", "Judging", "Comparison", "Gossip"
            )
        ),
        TabooCard(
            id = 424,
            word = "Tiffin Service",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Dabba", "Hostel", "Daily Food", "Roti", "Dal",
                "Lunch", "Aunty", "Monthly", "Vegetable", "Delivery",
                "Home Cooked", "Taste", "Pack", "Student", "Plate"
            )
        ),
        TabooCard(
            id = 425,
            word = "Steel Glasses / Thali",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Kitchen", "Wash", "Noise", "Heavy", "Water",
                "Plates", "Utensils", "Bartan", "Drop Sound", "Dinner",
                "Cupboard", "Permanent", "Silver Look", "Metal", "Desi"
            )
        ),
        TabooCard(
            id = 426,
            word = "Royal Enfield (Bullet)",
            category = "Food & Desi Life",
            bannedWords = listOf(
                "Dug Dug Sound", "Bike", "Silencer", "Heavy", "Thump",
                "Swag", "Classic 350", "Gedi", "Ride", "Cruiser",
                "Kick Start", "Petrol", "Noise", "Road", "Speed"
            )
        )
    )
}
