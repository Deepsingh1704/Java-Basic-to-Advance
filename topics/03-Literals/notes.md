# Literals

A literal is a fixed value written directly in the source code.

Example:

int age = 21;

21 is a literal.

---

# Integer Literals

10
100
-5

Default Type:

int

---

# Long Literals

long population = 8000000000L;

L tells Java that the value is a long literal.

---

# Floating Point Literals

10.5

Default Type:

double

---

# Float Literals

float price = 10.5f;

f tells Java that the value is a float.

---

# Character Literals

'A'
'B'
'1'

Data Type:

char

---

# Boolean Literals

true
false

Data Type:

boolean

---

# String Literals

"Hello"
"Java"

Data Type:

String

---

# Type Casting

Converting one data type into another.

---

# Widening Casting

Smaller type → Larger type

Example:

byte → short
short → int
int → long
float → double

Example:

int x = 10;
long y = x;

Automatic conversion.

Also called:

Implicit Casting

---

# Narrowing Casting

Larger type → Smaller type

Example:

double → float
long → int
int → byte

Example:

double d = 10.5;
int x = (int)d;

Manual conversion required.

Also called:

Explicit Casting

---

# Type Promotion

During arithmetic operations:

byte
short
char

are promoted to:

int

Example:

byte a = 10;
byte b = 20;

int c = a + b;

Reason:

a + b becomes int.

---

# Important Points

10 -> int
10L -> long
10.5 -> double
10.5f -> float
'A' -> char
true -> boolean

---

# Common Mistakes

❌ long x = 8000000000;

✅ long x = 8000000000L;

---

❌ byte c = a + b;

✅ int c = a + b;

---

❌ int x = 10.5;

✅ int x = (int)10.5;
