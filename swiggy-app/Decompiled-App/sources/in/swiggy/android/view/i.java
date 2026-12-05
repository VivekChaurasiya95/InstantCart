package in.swiggy.android.view;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import in.swiggy.dls.im.componentkit.stackedWidget.ThemedImageWithTextBelowTabStrip;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68265a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f68266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f68267d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f68268e;

    public /* synthetic */ i(StackedDocPreviewView stackedDocPreviewView, boolean z, int i2, int i3) {
        this.f68268e = stackedDocPreviewView;
        this.f68266c = z;
        this.b = i2;
        this.f68267d = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f68265a;
        int i3 = this.f68267d;
        boolean z = this.f68266c;
        int i4 = this.b;
        FrameLayout frameLayout = this.f68268e;
        switch (i2) {
            case 0:
                StackedDocPreviewView stackedDocPreviewView = (StackedDocPreviewView) frameLayout;
                ViewGroup.LayoutParams layoutParams = stackedDocPreviewView.f68175l.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                }
                layoutParams2.gravity = 17;
                ImageView imageView = stackedDocPreviewView.f68175l;
                if (z) {
                    imageView.setRotation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    layoutParams2.width = i4;
                    layoutParams2.height = i3;
                } else {
                    imageView.setRotation(90.0f);
                    layoutParams2.width = i3;
                    layoutParams2.height = i4;
                }
                stackedDocPreviewView.f68175l.setLayoutParams(layoutParams2);
                stackedDocPreviewView.f68175l.requestLayout();
                break;
            default:
                float f2 = ThemedImageWithTextBelowTabStrip.w;
                ((ThemedImageWithTextBelowTabStrip) frameLayout).e(i4, i3 + 1, z);
                break;
        }
    }

    public /* synthetic */ i(ThemedImageWithTextBelowTabStrip themedImageWithTextBelowTabStrip, int i2, boolean z, int i3) {
        this.f68268e = themedImageWithTextBelowTabStrip;
        this.b = i2;
        this.f68266c = z;
        this.f68267d = i3;
    }
}
