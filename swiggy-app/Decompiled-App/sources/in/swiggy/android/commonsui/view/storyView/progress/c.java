package in.swiggy.android.commonsui.view.storyView.progress;

import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.android.commonsui.ui.h;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public View f32973a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f32974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f32975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f32976e;

    public final void a() {
        View view = this.b;
        if (view != null) {
            view.setBackgroundResource(h.rounded_background_grey_progress);
        }
        if (view != null) {
            view.setVisibility(0);
        }
        b bVar = this.f32974c;
        if (bVar != null) {
            if (bVar != null) {
                bVar.setAnimationListener(null);
            }
            b bVar2 = this.f32974c;
            if (bVar2 != null) {
                bVar2.cancel();
            }
        }
    }

    public final long getProgress() {
        b bVar = this.f32974c;
        if (bVar == null) {
            return 0L;
        }
        if (bVar.f32972c && bVar.b == 0) {
            bVar.b = SystemClock.uptimeMillis() - bVar.getStartTime();
        }
        return bVar.b;
    }

    public final void setCallback(@NotNull a aVar) {
        aVar.getClass();
        this.f32976e = aVar;
    }

    public final void setDuration(long j2) {
        this.f32975d = j2;
    }
}
