package in.swiggy.android.track.databinding;

import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class i extends androidx.databinding.z {
    public static final SparseIntArray E;
    public in.swiggy.android.track.v4.viewmodels.r A;
    public final View B;
    public final DlsIcon C;
    public long D;
    public final CoordinatorLayout w;
    public final DlsTextView x;
    public final LinearLayout y;
    public final SwiggyCommonRecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.header_container, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, E);
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[5];
        this.w = coordinatorLayout;
        this.x = dlsTextView;
        this.y = linearLayout;
        this.z = swiggyCommonRecyclerView;
        this.D = -1L;
        coordinatorLayout.setTag(null);
        dlsTextView.setTag(null);
        View view2 = (View) objArrX[2];
        this.B = view2;
        view2.setTag(null);
        DlsIcon dlsIcon = (DlsIcon) objArrX[4];
        this.C = dlsIcon;
        dlsIcon.setTag(null);
        linearLayout.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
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
            this.D |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.track.v4.viewmodels.r) obj;
        synchronized (this) {
            this.D |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004d  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        int i2;
        int i3;
        boolean zG;
        Boolean bool;
        String str;
        androidx.databinding.q qVar;
        in.swiggy.android.track.v4.viewmodels.q qVar2;
        String str2;
        int iF;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.r rVar = this.A;
        long j3 = 32 & j2;
        HashMap map = j3 != 0 ? (HashMap) in.swiggy.android.track.q.f66378h.getF87262a() : null;
        long j4 = 48;
        long j5 = 52;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                str2 = null;
            } else {
                MutableLiveData mutableLiveData = rVar != null ? rVar.f67616j : null;
                O(0, mutableLiveData);
                if (mutableLiveData != null) {
                    str2 = (String) mutableLiveData.getValue();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 50) != 0) {
                i2 = 0;
                MutableLiveData mutableLiveData2 = rVar != null ? rVar.f67618l : null;
                O(1, mutableLiveData2);
                bool = mutableLiveData2 != null ? (Boolean) mutableLiveData2.getValue() : null;
                zG = androidx.databinding.z.G(bool);
            } else {
                i2 = 0;
                zG = false;
                bool = null;
            }
            if ((j2 & 52) != 0) {
                ObservableField observableField = rVar != null ? rVar.f67619m : null;
                R(2, observableField);
                iF = androidx.databinding.z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = i2;
            }
            qVar2 = ((j2 & 48) == 0 || rVar == null) ? null : rVar.t;
            if ((j2 & 56) != 0) {
                androidx.databinding.q qVar3 = rVar != null ? rVar.f67617k : null;
                T(3, qVar3);
                String str3 = str2;
                qVar = qVar3;
                i3 = iF;
                str = str3;
            } else {
                i3 = iF;
                str = str2;
                qVar = null;
            }
        } else {
            i2 = 0;
            j4 = 48;
            i3 = 0;
            zG = false;
            bool = null;
            str = null;
            qVar = null;
            qVar2 = null;
        }
        if ((j2 & 49) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
        }
        if ((j2 & 50) != 0) {
            View view = this.B;
            view.getClass();
            if (zG) {
                float width = view.getContext().getResources().getDisplayMetrics().widthPixels - view.getWidth();
                float[] fArr = new float[2];
                fArr[i2] = view.getTranslationX();
                fArr[1] = width;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", fArr);
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat.setDuration(800L);
                objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat.addListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 2));
                objectAnimatorOfFloat.setAutoCancel(true);
                objectAnimatorOfFloat.start();
            } else {
                float width2 = view.getWidth() + view.getContext().getResources().getDisplayMetrics().widthPixels;
                float[] fArr2 = new float[2];
                fArr2[i2] = view.getTranslationX();
                fArr2[1] = width2;
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", fArr2);
                objectAnimatorOfFloat2.setDuration(700L);
                objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                objectAnimatorOfFloat2.addListener(new in.swiggy.android.commonapp_kit.bindingAdapters.a(view, 3));
                objectAnimatorOfFloat2.setAutoCancel(true);
                objectAnimatorOfFloat2.start();
            }
            kotlin.jvm.internal.m.e(this.y, bool);
        } else {
            j5 = 52;
        }
        if ((j2 & j5) != 0) {
            kotlin.jvm.internal.m.d(this.C, i3);
        }
        if ((j2 & j4) != 0) {
            com.facebook.appevents.c.o0(this.C, qVar2);
        }
        if (j3 != 0) {
            SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.z;
            Drawable drawableQ = com.bumptech.glide.e.q(swiggyCommonRecyclerView.getContext(), in.swiggy.android.track.i.solid_line_divider_2dp);
            drawableQ.getClass();
            swiggyCommonRecyclerView.h(new in.swiggy.android.commonsui.view.decorations.a(drawableQ));
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 56) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 32L;
        }
        C();
    }
}
