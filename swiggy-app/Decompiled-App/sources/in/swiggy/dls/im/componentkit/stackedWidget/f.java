package in.swiggy.dls.im.componentkit.stackedWidget;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84305a;
    public final /* synthetic */ ThemedImageWithTextBelowTabStrip b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f84306c;

    public /* synthetic */ f(ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip, int i2, int i3) {
        this.f84305a = i3;
        this.b = themedImageWithTextBelowTabStrip;
        this.f84306c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f84305a;
        int i3 = 1;
        int i4 = this.f84306c;
        ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip = this.b;
        switch (i2) {
            case 0:
                float f2 = ThemedImageWithTextBelowTabStrip.w;
                themedImageWithTextBelowTabStrip.requestLayout();
                themedImageWithTextBelowTabStrip.post(new f(themedImageWithTextBelowTabStrip, i4, i3));
                break;
            default:
                if (themedImageWithTextBelowTabStrip.t) {
                    int i5 = 0;
                    themedImageWithTextBelowTabStrip.c(false);
                    themedImageWithTextBelowTabStrip.e(themedImageWithTextBelowTabStrip.r, 0, false);
                    boolean z = themedImageWithTextBelowTabStrip.t;
                    if (z) {
                        int i6 = i4 + 1;
                        if (z && i6 <= 5) {
                            themedImageWithTextBelowTabStrip.post(new f(themedImageWithTextBelowTabStrip, i6, i5));
                            break;
                        }
                    }
                }
                break;
        }
    }
}
