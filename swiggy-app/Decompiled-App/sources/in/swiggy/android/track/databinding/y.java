package in.swiggy.android.track.databinding;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.util.DoCkViewUtilsKt;
import in.swiggy.dls.componentkit.orderTracking.DlsCkCancelOrderProgressView;

/* JADX INFO: loaded from: classes7.dex */
public final class y extends androidx.databinding.z {
    public static final SparseIntArray F;
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.track.v4.viewmodels.widgetvm.m C;
    public final ConstraintLayout D;
    public long E;
    public final ImageView w;
    public final DlsTextView x;
    public final DlsCkCancelOrderProgressView y;
    public final ImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.track.j.title_subtitle_container, 7);
        sparseIntArray.put(in.swiggy.android.track.j.title_container, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, F);
        ImageView imageView = (ImageView) objArrX[6];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        DlsCkCancelOrderProgressView dlsCkCancelOrderProgressView = (DlsCkCancelOrderProgressView) objArrX[3];
        ImageView imageView2 = (ImageView) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = imageView;
        this.x = dlsTextView;
        this.y = dlsCkCancelOrderProgressView;
        this.z = imageView2;
        this.A = dlsTextView2;
        this.B = dlsTextView3;
        this.E = -1L;
        imageView.setTag(null);
        dlsTextView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        dlsCkCancelOrderProgressView.setTag(null);
        imageView2.setTag(null);
        dlsTextView2.setTag(null);
        dlsTextView3.setTag(null);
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
        this.C = (in.swiggy.android.track.v4.viewmodels.widgetvm.m) obj;
        synchronized (this) {
            this.E |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:51:0x0102  */
    /* JADX WARN: Code duplicated, block: B:55:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x010d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0111  */
    /* JADX WARN: Code duplicated, block: B:61:0x0118  */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int iIntValue;
        boolean z;
        Boolean bool;
        boolean z2;
        Drawable drawable;
        int i2;
        String body;
        String str;
        String str2;
        boolean z3;
        boolean z4;
        TextColor textColor;
        in.swiggy.android.track.v4.viewmodels.widgetvm.l lVar;
        String str3;
        String str4;
        Boolean bool2;
        String str5;
        int i3;
        int i4;
        Drawable drawable2;
        String str6;
        boolean z5;
        boolean z6;
        TextColor textColor2;
        String str7;
        int iF;
        int i5;
        Boolean bool3;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        boolean z7;
        StylizedText stylizedText;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.widgetvm.m mVar = this.C;
        long j6 = 48;
        if ((63 & j2) != 0) {
            if ((j2 & 48) != 0) {
                if (mVar != null) {
                    str2 = mVar.o;
                    j3 = 52;
                    textColor2 = mVar.t;
                    lVar = new in.swiggy.android.track.v4.viewmodels.widgetvm.l(mVar, 3);
                    j4 = 50;
                    str7 = mVar.f67748m;
                    str4 = mVar.s;
                    j5 = 49;
                    z2 = mVar.n;
                    iIntValue = ((Number) mVar.w.getF87262a()).intValue();
                    i2 = mVar.y;
                    z5 = mVar.A;
                    z6 = mVar.r;
                    i4 = 1;
                    stylizedText = mVar.q;
                    str6 = mVar.v;
                    z7 = mVar.f67742g;
                    drawable2 = (Drawable) mVar.f67747l.getF87262a();
                } else {
                    j3 = 52;
                    j4 = 50;
                    j5 = 49;
                    i4 = 1;
                    z7 = false;
                    drawable2 = null;
                    stylizedText = null;
                    str6 = null;
                    str2 = null;
                    z5 = false;
                    z6 = false;
                    textColor2 = null;
                    lVar = null;
                    str7 = null;
                    str4 = null;
                    z2 = false;
                    iIntValue = 0;
                    i2 = 0;
                }
                body = stylizedText != null ? stylizedText.getBody() : null;
                z = !z7;
            } else {
                j2 = j2;
                j6 = 48;
                j3 = 52;
                j4 = 50;
                j5 = 49;
                i4 = 1;
                z = false;
                drawable2 = null;
                body = null;
                str6 = null;
                str2 = null;
                z5 = false;
                z6 = false;
                textColor2 = null;
                lVar = null;
                str7 = null;
                str4 = null;
                z2 = false;
                iIntValue = 0;
                i2 = 0;
            }
            if ((j2 & j5) != 0) {
                MutableLiveData mutableLiveData3 = mVar != null ? mVar.x : null;
                O(0, mutableLiveData3);
                iF = androidx.databinding.z.F(mutableLiveData3 != null ? (Integer) mutableLiveData3.getValue() : null);
            } else {
                iF = 0;
            }
            if ((j2 & j4) != 0) {
                MutableLiveData mutableLiveData4 = mVar != null ? mVar.z : null;
                i5 = iF;
                O(i4, mutableLiveData4);
                bool3 = mutableLiveData4 != null ? (Boolean) mutableLiveData4.getValue() : null;
                if ((j2 & j3) != 0) {
                    if (mVar != null) {
                        mutableLiveData2 = mVar.u;
                    } else {
                        mutableLiveData2 = null;
                    }
                    bool = bool3;
                    O(2, mutableLiveData2);
                    bool2 = mutableLiveData2 != null ? (Boolean) mutableLiveData2.getValue() : null;
                    if ((j2 & 56) == 0) {
                        z3 = z5;
                        textColor = textColor2;
                        str5 = null;
                    } else {
                        if (mVar != null) {
                            mutableLiveData = mVar.p;
                        } else {
                            mutableLiveData = null;
                        }
                        O(3, mutableLiveData);
                        if (mutableLiveData != null) {
                            z3 = z5;
                            textColor = textColor2;
                            str5 = (String) mutableLiveData.getValue();
                        } else {
                            z3 = z5;
                            textColor = textColor2;
                            str5 = null;
                        }
                    }
                    str3 = str7;
                    z4 = z6;
                    str = str6;
                    drawable = drawable2;
                    i3 = i5;
                } else {
                    bool = bool3;
                }
                if ((j2 & 56) == 0) {
                    z3 = z5;
                    textColor = textColor2;
                    str5 = null;
                } else {
                    if (mVar != null) {
                        mutableLiveData = mVar.p;
                    } else {
                        mutableLiveData = null;
                    }
                    O(3, mutableLiveData);
                    if (mutableLiveData != null) {
                        z3 = z5;
                        textColor = textColor2;
                        str5 = (String) mutableLiveData.getValue();
                    } else {
                        z3 = z5;
                        textColor = textColor2;
                        str5 = null;
                    }
                }
                str3 = str7;
                z4 = z6;
                str = str6;
                drawable = drawable2;
                i3 = i5;
            } else {
                i5 = iF;
            }
            if ((j2 & j3) != 0) {
                if (mVar != null) {
                    mutableLiveData2 = mVar.u;
                } else {
                    mutableLiveData2 = null;
                }
                bool = bool3;
                O(2, mutableLiveData2);
                if (mutableLiveData2 != null) {
                }
                if ((j2 & 56) == 0) {
                    z3 = z5;
                    textColor = textColor2;
                    str5 = null;
                } else {
                    if (mVar != null) {
                        mutableLiveData = mVar.p;
                    } else {
                        mutableLiveData = null;
                    }
                    O(3, mutableLiveData);
                    if (mutableLiveData != null) {
                        z3 = z5;
                        textColor = textColor2;
                        str5 = (String) mutableLiveData.getValue();
                    } else {
                        z3 = z5;
                        textColor = textColor2;
                        str5 = null;
                    }
                }
                str3 = str7;
                z4 = z6;
                str = str6;
                drawable = drawable2;
                i3 = i5;
            } else {
                bool = bool3;
            }
            if ((j2 & 56) == 0) {
                z3 = z5;
                textColor = textColor2;
                str5 = null;
            } else {
                if (mVar != null) {
                    mutableLiveData = mVar.p;
                } else {
                    mutableLiveData = null;
                }
                O(3, mutableLiveData);
                if (mutableLiveData != null) {
                    z3 = z5;
                    textColor = textColor2;
                    str5 = (String) mutableLiveData.getValue();
                } else {
                    z3 = z5;
                    textColor = textColor2;
                    str5 = null;
                }
            }
            str3 = str7;
            z4 = z6;
            str = str6;
            drawable = drawable2;
            i3 = i5;
        } else {
            j2 = j2;
            j6 = 48;
            j3 = 52;
            j4 = 50;
            j5 = 49;
            iIntValue = 0;
            z = false;
            bool = null;
            z2 = false;
            drawable = null;
            i2 = 0;
            body = null;
            str = null;
            str2 = null;
            z3 = false;
            z4 = false;
            textColor = null;
            lVar = null;
            str3 = null;
            str4 = null;
            bool2 = null;
            str5 = null;
            i3 = 0;
        }
        if ((j2 & j6) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.w, iIntValue);
            com.facebook.appevents.c.o0(this.w, lVar);
            com.facebook.appevents.c.z0(this.w, z3);
            ImageView imageView = this.w;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.PASSIVE;
            com.google.android.play.core.splitinstall.l.Q(imageView, str, drawable, bucketKey$BucketKeyValue);
            DlsTextView dlsTextView = this.x;
            dlsTextView.getClass();
            String str8 = str2;
            if (str4 != null) {
                int iSafeParseColor$default = DoCkViewUtilsKt.safeParseColor$default(str4, 0, 1, null);
                GradientDrawable gradientDrawableD = x0.d(0);
                gradientDrawableD.setCornerRadius(dlsTextView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp));
                gradientDrawableD.setColor(iSafeParseColor$default);
                dlsTextView.setBackground(gradientDrawableD);
            }
            this.x.setText(body);
            com.facebook.appevents.c.z0(this.x, z4);
            com.facebook.appevents.c.e0(this.x, textColor);
            com.facebook.appevents.c.o0(this.D, lVar);
            this.D.setClickable(z);
            this.y.setMaxBarCount(i2);
            com.facebook.appevents.c.z0(this.z, z2);
            com.google.android.play.core.splitinstall.l.Q(this.z, str3, drawable, bucketKey$BucketKeyValue);
            com.bumptech.glide.d.y0(this.B, str8);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.e(this.y, bool);
        }
        if ((j2 & j5) != 0) {
            this.y.setActiveBarCount(i3);
        }
        if ((j2 & 56) != 0) {
            this.A.setText(str5);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.e(this.A, bool2);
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
