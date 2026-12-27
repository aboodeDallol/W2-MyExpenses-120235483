# MyExpenses — مصاريفي

تطبيق أندرويد عربي لإدارة المصاريف الشخصية حسب الأقسام، مع موازنة لكل قسم واحتساب تلقائي لإجمالي المصاريف.

## معلومات الطالب

- **الاسم:** عبدالله عبدالرحمن دلول
- **الرقم الجامعي:** 120235483

## صور المشروع

### 1. شاشة الأقسام

تعرض الشاشة الرئيسية الأقسام مع الموازنة وإجمالي المصاريف لكل قسم، ويتحول لون القيمة إلى الأحمر عند تجاوز موازنة القسم، كما يظهر في قسم «طعام» (`400.00 / 250.00`).

![شاشة الأقسام](screenshots/categories_screen.jpg)

### 2. جدول `expenses` في Database Inspector

صورة من Android Studio توضح جدول المصاريف `expenses` داخل قاعدة البيانات `expenses.db`.

![جدول expenses في Database Inspector](screenshots/expenses_table.png)

## فكرة التطبيق

يتكوّن التطبيق من شاشتين:

- **شاشة الأقسام:** إضافة قسم جديد (الاسم + الموازنة)، عرض الأقسام مع إجمالي المصاريف والموازنة، والضغط على القسم لفتح شاشة مصاريفه، والضغط المطوّل لحذف القسم.
- **شاشة المصاريف:** عرض مصاريف القسم المحدد، إضافة مصروف جديد (الوصف + المبلغ)، والضغط المطوّل على المصروف لحذفه.

## المزايا

- إضافة أقسام مع موازنة لكل قسم.
- عرض إجمالي المصاريف لكل قسم وإجمالي مصاريف التطبيق في أعلى الشاشة الرئيسية.
- تمييز القسم المتجاوز للموازنة باللون الأحمر.
- إضافة مصاريف داخل كل قسم مع الوصف والمبلغ.
- حذف المصروفات والأقسام بالضغط المطوّل مع رسالة تأكيد.
- حذف مصاريف القسم تلقائياً عند حذف القسم عن طريق Foreign Key مع `ON DELETE CASCADE`.
- تحديث الواجهة تلقائياً عند تغيّر البيانات باستخدام `LiveData`.
- واجهة عربية تدعم الاتجاه من اليمين إلى اليسار (RTL).

## التقنيات المستخدمة

| التقنية | الاستخدام |
|---|---|
| Java | لغة كتابة التطبيق |
| Android SDK | `minSdk 24` و`targetSdk 37` |
| Room `2.6.1` | قاعدة البيانات المحلية SQLite |
| LiveData `2.7.0` | تحديث الواجهة تلقائياً |
| RecyclerView | عرض قوائم الأقسام والمصاريف |
| Material Components | تصميم الواجهة والعناصر |
| Gradle Kotlin DSL | إدارة بناء المشروع |

## قاعدة البيانات

قاعدة البيانات اسمها `expenses.db`، وتحتوي على الجدولين التاليين:

### جدول `categories`

| العمود | النوع | الوصف |
|---|---|---|
| `id` | `INTEGER` (Primary Key, autoGenerate) | معرف القسم |
| `name` | `TEXT` | اسم القسم |
| `budget` | `REAL` | الموازنة المحددة للقسم |

### جدول `expenses`

| العمود | النوع | الوصف |
|---|---|---|
| `id` | `INTEGER` (Primary Key, autoGenerate) | معرف المصروف |
| `category_id` | `INTEGER` (Foreign Key → `categories.id`) | القسم التابع له المصروف |
| `title` | `TEXT` | وصف المصروف |
| `amount` | `REAL` | مبلغ المصروف |
| `createdAt` | `INTEGER` | وقت إنشاء المصروف بالمللي ثانية |

يوجد فهرس على العمود `category_id`، وعلاقة المفتاح الأجنبي تستخدم `ON DELETE CASCADE`؛ أي أن حذف القسم يحذف جميع المصاريف المرتبطة به.

## مراحل العمل (Commits)

تم بناء المشروع على ثلاث مراحل واضحة:

1. **إضافة كيانات Room وقاعدة البيانات** — `Add Room entities and database`
   - إعداد مشروع Gradle وواجهة التطبيق الأساسية.
   - إضافة `Category` و`Expense` و`CategoryTotal` و`ExpenseDatabase`.
2. **إضافة DAOs وشاشة الأقسام** — `Add DAOs and categories screen`
   - إضافة `CategoryDao` و`ExpenseDao` وربطهما بقاعدة البيانات.
   - إضافة `MainActivity` و`CategoryAdapter` وتخطيطات شاشة الأقسام.
3. **إضافة شاشة المصاريف والواجهة النهائية** — `Add expenses screen and final UI`
   - إضافة `ExpensesActivity` و`ExpenseAdapter` وتخطيطات شاشة المصاريف.
   - إكمال `AndroidManifest.xml` وإضافة `README.md` وصور المشروع.

## هيكل المشروع

```text
MyExpenses/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/myexpenses/
│       │   ├── Category.java
│       │   ├── CategoryTotal.java
│       │   ├── Expense.java
│       │   ├── ExpenseDatabase.java
│       │   ├── CategoryDao.java
│       │   ├── ExpenseDao.java
│       │   ├── CategoryAdapter.java
│       │   ├── ExpenseAdapter.java
│       │   ├── MainActivity.java
│       │   └── ExpensesActivity.java
│       └── res/layout/
│           ├── activity_main.xml
│           ├── item_category.xml
│           ├── activity_expenses.xml
│           └── item_expense.xml
├── screenshots/
│   ├── categories_screen.jpg
│   └── expenses_table.png
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradlew
├── gradlew.bat
└── README.md
```

## طريقة التشغيل

1. افتح المجلد في Android Studio.
2. انتظر اكتمال مزامنة Gradle.
3. شغّل التطبيق على محاكي (Emulator) أو جهاز أندرويد بنظام API 24 أو أحدث.
4. أضف قسماً من الشاشة الرئيسية، ثم اضغط عليه لإدارة مصاريفه.

يمكن أيضاً بناء نسخة Debug من سطر الأوامر:

```bash
./gradlew assembleDebug
```
