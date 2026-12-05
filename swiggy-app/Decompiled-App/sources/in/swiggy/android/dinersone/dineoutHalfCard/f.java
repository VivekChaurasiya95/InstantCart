package in.swiggy.android.dinersone.dineoutHalfCard;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41547a;
    public final float b;

    public /* synthetic */ f(float f2, int i2) {
        this.f41547a = i2;
        this.b = f2;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        switch (this.f41547a) {
            case 0:
                if (view != null && outline != null) {
                    int width = view.getWidth();
                    float height = view.getHeight();
                    float f2 = this.b;
                    outline.setRoundRect(0, 0, width, (int) (height + f2), f2);
                    break;
                }
                break;
            case 1:
                if (outline != null) {
                    outline.setRoundRect(0, 0, view != null ? view.getWidth() : 0, view != null ? view.getHeight() : 0, this.b);
                }
                break;
            case 2:
                view.getClass();
                outline.getClass();
                if (!view.isPressed() && view.getElevation() != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    Rect rect = new Rect();
                    Drawable background = view.getBackground();
                    if (background != null) {
                        background.copyBounds(rect);
                    }
                    rect.top += (int) (view.getElevation() * 0.25f);
                    outline.setRoundRect(rect, this.b);
                    break;
                }
                break;
            case 3:
                view.getClass();
                outline.getClass();
                int width2 = view.getWidth();
                float height2 = view.getHeight();
                float f3 = this.b;
                outline.setRoundRect(0, 0, width2, (int) (height2 + f3), f3);
                break;
            case 4:
                if (view != null && outline != null) {
                    int width3 = view.getWidth();
                    float height3 = view.getHeight();
                    float f4 = this.b;
                    outline.setRoundRect(0, 0, width3, (int) (height3 + f4), f4);
                    break;
                }
                break;
            case 5:
                if (view != null && outline != null) {
                    int width4 = view.getWidth();
                    float height4 = view.getHeight();
                    float f5 = this.b;
                    outline.setRoundRect(0, 0, width4, (int) (height4 + f5), f5);
                    break;
                }
                break;
            case 6:
                if (outline != null) {
                    view.getClass();
                    int width5 = view.getWidth();
                    float height5 = view.getHeight();
                    float f6 = this.b;
                    outline.setRoundRect(0, 0, width5, (int) (height5 + f6), f6);
                }
                break;
            case 7:
                if (outline != null) {
                    view.getClass();
                    int width6 = view.getWidth();
                    float height6 = view.getHeight();
                    float f7 = this.b;
                    outline.setRoundRect(0, 0, width6, (int) (height6 + f7), f7);
                }
                break;
            case 8:
                if (view != null && outline != null) {
                    int width7 = view.getWidth();
                    float height7 = view.getHeight();
                    float f8 = this.b;
                    outline.setRoundRect(0, 0, width7, (int) (height7 + f8), f8);
                    break;
                }
                break;
            case 9:
                if (view != null && outline != null) {
                    int width8 = view.getWidth();
                    float height8 = view.getHeight();
                    float f9 = this.b;
                    outline.setRoundRect(0, 0, width8, (int) (height8 + f9), f9);
                    break;
                }
                break;
            case 10:
                if (outline != null) {
                    outline.setRoundRect(1, 1, (view != null ? view.getWidth() : 0) - 1, (view != null ? view.getHeight() : 0) - 1, this.b);
                }
                break;
            case 11:
                if (outline != null) {
                    outline.setRoundRect(3, 3, (view != null ? view.getWidth() : 0) - 3, (view != null ? view.getHeight() : 0) - 3, this.b);
                }
                break;
            case 12:
                view.getClass();
                outline.getClass();
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.b);
                break;
            case 13:
                view.getClass();
                outline.getClass();
                int width9 = view.getWidth();
                float height9 = view.getHeight();
                float f10 = this.b;
                outline.setRoundRect(0, 0, width9, (int) (height9 + f10), f10);
                break;
            case 14:
                if (view != null && outline != null) {
                    outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.b);
                    break;
                }
                break;
            case 15:
                view.getClass();
                outline.getClass();
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.b);
                break;
            default:
                if (outline != null) {
                    outline.setRoundRect(0, 0, view != null ? view.getWidth() : 0, view != null ? view.getHeight() : 0, this.b);
                }
                break;
        }
    }

    public /* synthetic */ f(int i2, float f2, boolean z) {
        this.f41547a = i2;
        this.b = f2;
    }
}
