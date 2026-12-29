export const CITIES = ["Vijayawada", "Hyderabad", "Bengaluru", "Visakhapatnam", "Chennai", "Tirupati", "Guntur"];

export const OFFERS = [
  { code: "PULSE150", title: "Flat ₹150 OFF", desc: "On first booking above ₹600", badge: "NEW USER" },
  { code: "APHYD10", title: "10% Instant Discount", desc: "Vijayawada ↔ Hyderabad AC Sleeper", badge: "POPULAR" },
  { code: "UPIBACK50", title: "₹50 UPI Cashback", desc: "Pay with GPay, PhonePe, Paytm or BHIM", badge: "UPI" },
  { code: "GREEN25", title: "₹25 Eco Reward", desc: "Travel on Pulse Assured Electric/EV coaches", badge: "ECO" },
];

export const SRTC_PARTNERS = [
  { name: "APSRTC", full: "Andhra Pradesh State Road Transport", buses: "2,400+ daily", color: "from-red-700 to-red-900" },
  { name: "TGSRTC", full: "Telangana State Road Transport", buses: "1,950+ daily", color: "from-emerald-700 to-emerald-900" },
  { name: "KSRTC", full: "Karnataka State Road Transport", buses: "3,100+ daily", color: "from-blue-800 to-indigo-950" },
  { name: "TNSTC", full: "Tamil Nadu State Transport", buses: "2,800+ daily", color: "from-amber-700 to-orange-900" },
];

export const PRIVATE_TRAVELS = [
  { name: "Orange Travels", rating: "4.7", routes: "120+ routes" },
  { name: "Morning Star Travels", rating: "4.6", routes: "95+ routes" },
  { name: "VRL Travels", rating: "4.5", routes: "210+ routes" },
  { name: "Kaveri Travels", rating: "4.4", routes: "80+ routes" },
];

export const MOST_SEARCHED_ROUTES = [
  { from: "Vijayawada", to: "Hyderabad", price: "₹640" },
  { from: "Hyderabad", to: "Bengaluru", price: "₹999" },
  { from: "Vijayawada", to: "Visakhapatnam", price: "₹590" },
  { from: "Hyderabad", to: "Chennai", price: "₹1,150" },
  { from: "Guntur", to: "Hyderabad", price: "₹680" },
  { from: "Tirupati", to: "Bengaluru", price: "₹550" },
];

export const FALLBACK_SCHEDULES = [
  {
    id: 1,
    sourceCity: "Vijayawada",
    destinationCity: "Hyderabad",
    operatorName: "Orange Travels",
    busNumber: "AP39TJ1122",
    busType: "Volvo 9600 AC Sleeper (2+1)",
    departureTime: "22:30",
    arrivalTime: "04:00",
    duration: "5h 30m",
    fare: 899,
    totalSeats: 36,
    rating: 4.7,
    boardingPoints: "Benz Circle,PNBS,Varadhi",
    droppingPoints: "LB Nagar,Ameerpet,Gachibowli",
    amenities: "WiFi,Charging,Blanket,Live GPS,Water",
  },
  {
    id: 2,
    sourceCity: "Vijayawada",
    destinationCity: "Hyderabad",
    operatorName: "Morning Star Travels",
    busNumber: "TS09UB4455",
    busType: "BharatBenz AC Sleeper (2+1)",
    departureTime: "23:15",
    arrivalTime: "04:45",
    duration: "5h 30m",
    fare: 849,
    totalSeats: 36,
    rating: 4.6,
    boardingPoints: "Auto Nagar,Benz Circle,PNBS",
    droppingPoints: "Kothapet,SR Nagar,Madhapur",
    amenities: "WiFi,Charging,Reading Light,Live GPS",
  },
  {
    id: 3,
    sourceCity: "Vijayawada",
    destinationCity: "Hyderabad",
    operatorName: "APSRTC Garuda Plus",
    busNumber: "AP16Z7788",
    busType: "AC Multi-Axle Semi-Sleeper (2+2)",
    departureTime: "06:30",
    arrivalTime: "12:15",
    duration: "5h 45m",
    fare: 640,
    totalSeats: 40,
    rating: 4.5,
    boardingPoints: "PNBS Platform 4,Ibrahimpatnam",
    droppingPoints: "Dilsukhnagar,MGBS,KPHB",
    amenities: "Charging,Water,Live GPS",
  },
];
