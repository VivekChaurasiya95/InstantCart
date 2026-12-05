package in.swiggy.dls.do_component_kit.utils.viewAnimationHelper;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.work.impl.model.p;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RevealDirection f83276a;
    public float b;

    public d(RevealDirection revealDirection) {
        this.f83276a = revealDirection;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        view.getClass();
        outline.getClass();
        int width = view.getWidth();
        int height = view.getHeight();
        int i2 = c.f83275a[this.f83276a.ordinal()];
        if (i2 == 1) {
            outline.setRect(0, (int) ((1.0f - this.b) * height), width, height);
            return;
        }
        if (i2 == 2) {
            outline.setRect(0, 0, width, (int) (height * this.b));
            return;
        }
        if (i2 == 3) {
            outline.setRect(0, 0, (int) (width * this.b), height);
        } else if (i2 != 4) {
            p.j();
        } else {
            outline.setRect((int) ((1.0f - this.b) * width), 0, width, height);
        }
    }
}
