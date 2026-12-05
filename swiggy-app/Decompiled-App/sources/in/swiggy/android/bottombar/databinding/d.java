package in.swiggy.android.bottombar.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.bottombar.q;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends c {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(q.image_view_stub, 1);
        sparseIntArray.put(q.lottie_view_stub, 2);
        sparseIntArray.put(q.iv_container, 7);
        sparseIntArray.put(q.shimmer_container, 8);
    }

    public d(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 9, null, H);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[4];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[1]);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        super(gVar, view, appCompatImageView, bVar, constraintLayout, new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]), (View) objArrX[6], (ShimmerFrameLayout) objArrX[8], (AppCompatImageView) objArrX[3], (DlsTextView) objArrX[5]);
        this.G = -1L;
        this.w.setTag(null);
        this.x.f6555e = this;
        this.y.setTag(null);
        this.z.f6555e = this;
        this.A.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.bottombar.d) obj);
        return true;
    }

    @Override // in.swiggy.android.bottombar.databinding.c
    public final void Z(in.swiggy.android.bottombar.d dVar) {
        this.E = dVar;
        synchronized (this) {
            this.G |= 16;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x0103  */
    /* JADX WARN: Code duplicated, block: B:85:0x010c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0118  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        TextColor textColor;
        String str;
        Drawable drawable;
        ThemeType themeType;
        String str2;
        String str3;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        boolean z2;
        String str4;
        int i6;
        TextColor textColor2;
        ThemeType themeType2;
        long j7;
        ObservableBoolean observableBoolean;
        boolean z3;
        CreativeType creativeType;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.bottombar.d dVar = this.E;
        if ((63 & j2) != 0) {
            long j8 = j2 & 48;
            j3 = 56;
            if (j8 != 0) {
                if (dVar != null) {
                    str = dVar.f30787a;
                    creativeType = dVar.f30795j;
                    j4 = 52;
                    drawable = dVar.f30793h;
                    str4 = dVar.f30788c;
                    j5 = 50;
                    z = dVar.n;
                    z3 = dVar.f30796k;
                    j6 = 49;
                    str2 = dVar.b;
                } else {
                    j4 = 52;
                    j5 = 50;
                    j6 = 49;
                    z = false;
                    z3 = false;
                    str = null;
                    creativeType = null;
                    drawable = null;
                    str4 = null;
                    str2 = null;
                }
                if (j8 != 0) {
                    j2 |= z3 ? 512L : 256L;
                }
                boolean z4 = creativeType == CreativeType.IMAGE;
                boolean z5 = creativeType == CreativeType.LOTTIE;
                i5 = z3 ? 0 : 8;
                if ((j2 & 48) != 0) {
                    j2 |= z4 ? 128L : 64L;
                }
                if ((j2 & 48) != 0) {
                    j2 |= z5 ? 2048L : FileUtils.ONE_KB;
                }
                i3 = z4 ? 0 : 8;
                i4 = z5 ? 0 : 8;
            } else {
                j4 = 52;
                j5 = 50;
                j6 = 49;
                i3 = 0;
                i4 = 0;
                z = false;
                i5 = 0;
                str = null;
                drawable = null;
                str4 = null;
                str2 = null;
            }
            if ((j2 & j6) == 0) {
                i6 = 0;
            } else {
                ObservableInt observableInt = dVar != null ? dVar.f30794i : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i6 = observableInt.b;
                } else {
                    i6 = 0;
                }
            }
            if ((j2 & j5) == 0) {
                textColor2 = null;
            } else {
                ObservableField observableField = dVar != null ? dVar.f30789d : null;
                R(1, observableField);
                if (observableField != null) {
                    textColor2 = (TextColor) observableField.e();
                } else {
                    textColor2 = null;
                }
            }
            if ((j2 & j4) != 0) {
                ObservableField observableField2 = dVar != null ? dVar.r : null;
                R(2, observableField2);
                if (observableField2 != null) {
                    themeType2 = (ThemeType) observableField2.e();
                }
                if ((j2 & 56) != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    j7 = j2;
                    R(3, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                        j2 = j7;
                    }
                    str3 = str4;
                    themeType = themeType2;
                    textColor = textColor2;
                    i2 = i6;
                } else {
                    j7 = j2;
                }
                j2 = j7;
                z2 = false;
                str3 = str4;
                themeType = themeType2;
                textColor = textColor2;
                i2 = i6;
            }
            themeType2 = null;
            if ((j2 & 56) != 0) {
                if (dVar != null) {
                    observableBoolean = dVar.s;
                } else {
                    observableBoolean = null;
                }
                j7 = j2;
                R(3, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                    j2 = j7;
                }
                str3 = str4;
                themeType = themeType2;
                textColor = textColor2;
                i2 = i6;
            } else {
                j7 = j2;
            }
            j2 = j7;
            z2 = false;
            str3 = str4;
            themeType = themeType2;
            textColor = textColor2;
            i2 = i6;
        } else {
            j3 = 56;
            j4 = 52;
            j5 = 50;
            j6 = 49;
            textColor = null;
            str = null;
            drawable = null;
            themeType = null;
            str2 = null;
            str3 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            z = false;
            i5 = 0;
            z2 = false;
        }
        if ((j2 & j6) != 0) {
            m.d(this.w, i2);
        }
        if ((j2 & 48) != 0) {
            if (!this.x.m()) {
                m.d((ViewStub) this.x.f6552a, i3);
            }
            if (this.x.m()) {
                ((z) this.x.b).N(225, dVar);
            }
            final ConstraintLayout constraintLayout = this.y;
            constraintLayout.getClass();
            if (z) {
                final View viewFindViewById = constraintLayout.findViewById(q.iv_container);
                final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                constraintLayout.setOnTouchListener(new View.OnTouchListener() { // from class: in.swiggy.android.bottombar.b
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        int action = motionEvent.getAction();
                        Ref$BooleanRef ref$BooleanRef2 = ref$BooleanRef;
                        View view2 = viewFindViewById;
                        Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                        if (action != 0) {
                            if (action == 1 || action == 3) {
                                Runnable runnable = (Runnable) ref$ObjectRef2.f87429a;
                                if (runnable != null) {
                                    view2.removeCallbacks(runnable);
                                }
                                if (!ref$BooleanRef2.f87424a) {
                                    ref$BooleanRef2.f87424a = true;
                                    view2.animate().cancel();
                                    view2.animate().scaleX(0.9f).scaleY(0.9f).setDuration(50L).withEndAction(new com.swiggy.android.dw.renderer.view.utils.video.a(view2, 2)).start();
                                }
                            }
                            return false;
                        }
                        ref$BooleanRef2.f87424a = false;
                        in.swiggy.android.widget.grid.meals.view.di.a.C(constraintLayout, Haptic.Neutral);
                        view2.animate().cancel();
                        view2.animate().scaleX(0.9f).scaleY(0.9f).setDuration(100L).setInterpolator(new DecelerateInterpolator()).start();
                        Runnable runnable2 = (Runnable) ref$ObjectRef2.f87429a;
                        if (runnable2 != null) {
                            view2.removeCallbacks(runnable2);
                        }
                        com.moengage.campaigns.core.internal.ulink.d dVar2 = new com.moengage.campaigns.core.internal.ulink.d(27, ref$BooleanRef2, view2);
                        ref$ObjectRef2.f87429a = dVar2;
                        view2.postDelayed(dVar2, 800L);
                        return false;
                    }
                });
            }
            com.facebook.appevents.c.W(this.y, str3, null, null, null, null);
            if (!this.z.m()) {
                m.d((ViewStub) this.z.f6552a, i4);
            }
            if (this.z.m()) {
                ((z) this.z.b).N(225, dVar);
            }
            m.d(this.A, i5);
            this.C.setImageDrawable(drawable);
            com.bumptech.glide.d.y0(this.D, str);
            if (z.p >= 4) {
                this.y.setContentDescription(str2);
            }
        }
        if ((32 & j2) != 0) {
            if (this.x.m()) {
                ((z) this.x.b).N(165, this.B);
            }
            if (this.z.m()) {
                ((z) this.z.b).N(165, this.B);
            }
        }
        if ((j2 & j5) != 0) {
            this.D.setTextColor(textColor);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.cloudbridge.c.b0(this.D, themeType);
        }
        if ((j2 & j3) != 0) {
            DlsTextView dlsTextView = this.D;
            dlsTextView.getClass();
            if (z2) {
                dlsTextView.setPaintFlags(dlsTextView.getPaintFlags() | 8);
            } else {
                dlsTextView.setPaintFlags(dlsTextView.getPaintFlags() & (-9));
            }
        }
        z zVar = (z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
        z zVar2 = (z) this.z.b;
        if (zVar2 != null) {
            zVar2.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 32L;
        }
        C();
    }
}
