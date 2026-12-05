package androidx.camera.view.impl;

import android.graphics.Point;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.appsflyer.internal.i;
import com.facebook.appevents.codeless.j;
import com.github.chrisbanes.photoview.n;
import com.mixpanel.android.sessionreplay.models.f;
import com.mixpanel.android.sessionreplay.tracking.c;
import com.mixpanel.android.sessionreplay.tracking.h;
import in.swiggy.android.dochatbot.ui.ChatBotScreenFragment;
import in.swiggy.dls.im.componentkit.image.ZoomableImageView;
import java.util.Timer;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends GestureDetector.SimpleOnGestureListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2007a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f2007a = i2;
        this.b = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.f2007a) {
            case 0:
                motionEvent.getClass();
                motionEvent.getX();
                motionEvent.getY();
                return true;
            case 4:
                motionEvent.getClass();
                ZoomableImageView zoomableImageView = (ZoomableImageView) this.b;
                if (zoomableImageView.getScaleFactor$im_component_kit() <= 1.0f) {
                    return false;
                }
                zoomableImageView.c();
                return true;
            default:
                return super.onDoubleTap(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        int i2 = 1;
        switch (this.f2007a) {
            case 2:
                motionEvent.getClass();
                h hVar = (h) this.b;
                float x = motionEvent.getX();
                float f2 = hVar.f23814d;
                hVar.f23815e = new Point((int) (x / f2), (int) (motionEvent.getY() / f2));
                com.mixpanel.android.sessionreplay.h hVar2 = hVar.f23812a;
                if (hVar2.s == null) {
                    Timer timer = new Timer(false);
                    timer.schedule(new j(hVar2, i2), 0L, 150L);
                    hVar2.s = timer;
                }
                return true;
            case 3:
                motionEvent.getClass();
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        switch (this.f2007a) {
            case 1:
                return false;
            case 2:
            default:
                return super.onFling(motionEvent, motionEvent2, f2, f3);
            case 3:
                motionEvent2.getClass();
                if (f3 <= 500.0f || Math.abs(f2) >= Math.abs(f3)) {
                    return false;
                }
                ChatBotScreenFragment chatBotScreenFragment = (ChatBotScreenFragment) this.b;
                int i2 = ChatBotScreenFragment.g1;
                chatBotScreenFragment.A1();
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        switch (this.f2007a) {
            case 1:
                n nVar = (n) this.b;
                View.OnLongClickListener onLongClickListener = nVar.q;
                if (onLongClickListener != null) {
                    onLongClickListener.onLongClick(nVar.f16508h);
                }
                break;
            default:
                super.onLongPress(motionEvent);
                break;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f2, float f3) {
        int i2 = this.f2007a;
        Object obj = this.b;
        switch (i2) {
            case 2:
                motionEvent2.getClass();
                h hVar = (h) obj;
                i iVar = hVar.f23819i;
                Handler handler = hVar.f23813c;
                if (!hVar.f23816f) {
                    hVar.f23816f = true;
                }
                hVar.f23817g = motionEvent2.getX();
                hVar.f23818h = motionEvent2.getY();
                handler.removeCallbacks(iVar);
                handler.postDelayed(iVar, 200L);
                return true;
            case 3:
                motionEvent2.getClass();
                if (f3 >= -50.0f) {
                    return false;
                }
                int i3 = ChatBotScreenFragment.g1;
                ((ChatBotScreenFragment) obj).A1();
                return true;
            default:
                return super.onScroll(motionEvent, motionEvent2, f2, f3);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        switch (this.f2007a) {
            case 2:
                motionEvent.getClass();
                h hVar = (h) this.b;
                float x = motionEvent.getX();
                float f2 = hVar.f23814d;
                c.b.a(new f(new Point((int) (x / f2), (int) (motionEvent.getY() / f2)), new Point((int) (motionEvent.getX() / f2), (int) (motionEvent.getY() / f2)), false, null));
                com.mixpanel.android.sessionreplay.h hVar2 = hVar.f23812a;
                Timer timer = hVar2.s;
                if (timer != null) {
                    timer.cancel();
                }
                hVar2.s = null;
                return true;
            default:
                return super.onSingleTapUp(motionEvent);
        }
    }
}
