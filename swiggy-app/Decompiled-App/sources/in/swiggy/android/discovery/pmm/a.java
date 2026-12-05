package in.swiggy.android.discovery.pmm;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f42307a = new a();
    public static FoodPmmOrchestrator$PmmType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static FoodPmmOrchestrator$PmmType f42308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static FoodPmmOrchestrator$PmmType f42309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f42310e;

    public static boolean f(FoodPmmOrchestrator$PmmType foodPmmOrchestrator$PmmType) {
        a aVar = f42307a;
        synchronized (aVar) {
            foodPmmOrchestrator$PmmType.getClass();
            if (!aVar.a(foodPmmOrchestrator$PmmType)) {
                return false;
            }
            f42308c = foodPmmOrchestrator$PmmType;
            b = null;
            f42309d = foodPmmOrchestrator$PmmType;
            return true;
        }
    }

    public final synchronized boolean a(FoodPmmOrchestrator$PmmType foodPmmOrchestrator$PmmType) {
        try {
            foodPmmOrchestrator$PmmType.getClass();
            if (f42308c == null && (foodPmmOrchestrator$PmmType != FoodPmmOrchestrator$PmmType.AI_SEARCH || !f42310e)) {
                FoodPmmOrchestrator$PmmType foodPmmOrchestrator$PmmType2 = b;
                if (foodPmmOrchestrator$PmmType2 == null) {
                    return true;
                }
                return foodPmmOrchestrator$PmmType2 == foodPmmOrchestrator$PmmType || foodPmmOrchestrator$PmmType.getPriority() < foodPmmOrchestrator$PmmType2.getPriority();
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        b = null;
        f42308c = null;
        f42309d = null;
        f42310e = false;
    }

    public final synchronized void c(FoodPmmOrchestrator$PmmType foodPmmOrchestrator$PmmType) {
        try {
            foodPmmOrchestrator$PmmType.getClass();
            if (f42309d == foodPmmOrchestrator$PmmType) {
                f42309d = null;
            }
            if (b == foodPmmOrchestrator$PmmType) {
                b = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d() {
        f42310e = true;
    }

    public final synchronized void e(FoodPmmOrchestrator$PmmType foodPmmOrchestrator$PmmType) {
        foodPmmOrchestrator$PmmType.getClass();
        if (b == foodPmmOrchestrator$PmmType) {
            b = null;
        }
    }
}
