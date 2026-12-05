package in.swiggy.android.dash.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commonsui.view.SwiggyEditTextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class n extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final SwiggyEditTextView A;
    public m B;
    public m C;
    public final com.google.android.material.internal.l D;
    public long E;
    public final Button w;
    public in.swiggy.android.dash.feedback.b x;
    public final RelativeLayout y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dash.h.bottom_layout, 4);
        sparseIntArray.put(in.swiggy.android.dash.h.feedback_comment_edit_text, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, F);
        Button button = (Button) objArrX[3];
        this.w = button;
        this.D = new com.google.android.material.internal.l(this, 21);
        this.E = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        this.y = relativeLayout;
        relativeLayout.setTag(null);
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        this.z = recyclerView;
        recyclerView.setTag(null);
        SwiggyEditTextView swiggyEditTextView = (SwiggyEditTextView) objArrX[2];
        this.A = swiggyEditTextView;
        swiggyEditTextView.setTag(null);
        button.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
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
            this.E |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.dash.feedback.b) obj;
        synchronized (this) {
            this.E |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        String str;
        ObservableArrayList observableArrayList;
        m mVar;
        m mVar2;
        String str2;
        boolean z;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.dash.feedback.b bVar = this.x;
        int i2 = 1;
        int i3 = 0;
        if ((63 & j2) != 0) {
            if ((j2 & 49) != 0) {
                observableArrayList = bVar != null ? bVar.f40797d : null;
                T(0, observableArrayList);
            } else {
                observableArrayList = null;
            }
            if ((j2 & 48) == 0 || bVar == null) {
                j4 = 56;
                mVar = null;
                mVar2 = null;
            } else {
                j4 = 56;
                mVar = this.B;
                if (mVar == null) {
                    mVar = new m(i2);
                    this.B = mVar;
                }
                mVar.b = bVar;
                mVar2 = this.C;
                if (mVar2 == null) {
                    mVar2 = new m(i3);
                    this.C = mVar2;
                }
                mVar2.b = bVar;
            }
            if ((j2 & 50) == 0) {
                z = false;
            } else {
                ObservableBoolean observableBoolean = bVar != null ? bVar.f40800g : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            j3 = 52;
            if ((j2 & 52) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = bVar != null ? bVar.f40799f : null;
                R(2, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & j4) == 0) {
                str = null;
            } else {
                ObservableField observableField2 = bVar != null ? bVar.f40798e : null;
                R(3, observableField2);
                if (observableField2 != null) {
                    str = (String) observableField2.e();
                } else {
                    str = null;
                }
            }
        } else {
            j3 = 52;
            j4 = 56;
            str = null;
            observableArrayList = null;
            mVar = null;
            mVar2 = null;
            str2 = null;
            z = false;
        }
        long j5 = j2 & 32;
        HashMap map = j5 != 0 ? (HashMap) in.swiggy.android.dash.binding.c.f40776l.getF87262a() : null;
        if ((j2 & 48) != 0) {
            com.facebook.appevents.c.o0(this.y, mVar);
            com.facebook.appevents.c.o0(this.w, mVar2);
        }
        if (j5 != 0) {
            androidx.camera.core.impl.utils.executor.i.W(this.z, map);
            androidx.camera.core.impl.utils.executor.i.d0(this.z, true);
            com.bumptech.glide.d.z0(this.A, null, this.D);
        }
        if ((j2 & 49) != 0) {
            androidx.camera.core.impl.utils.executor.i.b0(this.z, observableArrayList);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
        if ((j2 & 50) != 0) {
            this.w.setEnabled(z);
        }
        if ((j2 & j3) != 0) {
            com.bumptech.glide.d.y0(this.w, str2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 32L;
        }
        C();
    }
}
