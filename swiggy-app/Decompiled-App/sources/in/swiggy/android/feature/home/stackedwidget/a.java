package in.swiggy.android.feature.home.stackedwidget;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49076a;
    public final /* synthetic */ DineoutSlidingSelectorLayout b;

    public /* synthetic */ a(DineoutSlidingSelectorLayout dineoutSlidingSelectorLayout, int i2) {
        this.f49076a = i2;
        this.b = dineoutSlidingSelectorLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f49076a;
        DineoutSlidingSelectorLayout dineoutSlidingSelectorLayout = this.b;
        switch (i2) {
            case 0:
                int i3 = DineoutSlidingSelectorLayout.t;
                dineoutSlidingSelectorLayout.h();
                break;
            default:
                DineoutSlidingSelectorLayout.a(dineoutSlidingSelectorLayout);
                break;
        }
    }
}
