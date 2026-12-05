package in.swiggy.android.widget.item.label.databinding;

import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import com.facebook.appevents.c;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.listing.label.model.LabelSpacing;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.widget.item.label.d;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends z {
    public final View A;
    public final View B;
    public final AppCompatImageView C;
    public d D;
    public long E;
    public final ConstraintLayout w;
    public final LinearLayout x;
    public final DlsTextView y;
    public final LinearLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        LinearLayout linearLayout2 = (LinearLayout) objArrX[2];
        View view2 = (View) objArrX[6];
        View view3 = (View) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        this.w = constraintLayout;
        this.x = linearLayout;
        this.y = dlsTextView;
        this.z = linearLayout2;
        this.A = view2;
        this.B = view3;
        this.C = appCompatImageView;
        this.E = -1L;
        constraintLayout.setTag(null);
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        linearLayout2.setTag(null);
        view2.setTag(null);
        view3.setTag(null);
        appCompatImageView.setTag(null);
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
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((d) obj);
        return true;
    }

    public final void Z(d dVar) {
        this.D = dVar;
        synchronized (this) {
            this.E |= 8;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x01b6  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float right;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float bottom;
        long j6;
        int i2;
        e eVar;
        in.swiggy.android.listingkit.model.a aVar;
        TextColor textColor;
        TextStyle textStyle;
        TextStyleV2 textStyleV2;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        String str;
        String str2;
        String str3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z3;
        float left;
        float bottom2;
        float top;
        float right2;
        float left2;
        String text;
        TextColor textColor2;
        int i10;
        int i11;
        int i12;
        in.swiggy.android.listingkit.model.a aVar2;
        int i13;
        boolean z4;
        e eVar2;
        TextStyleV2 textStyleV3;
        long j7;
        int iF;
        ObservableBoolean observableBoolean;
        int i14;
        SearchLabel searchLabel;
        LabelSpacing labelSpacing;
        LabelSpacing labelSpacing2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        d dVar = this.D;
        long j8 = 31 & j2;
        long j9 = 24;
        float top2 = b.DEFAULT_ASPECT_RATIO;
        if (j8 != 0) {
            long j10 = j2 & 24;
            if (j10 != 0) {
                if (dVar != null) {
                    i10 = dVar.B;
                    j3 = 26;
                    textStyle = dVar.v;
                    labelSpacing = (LabelSpacing) dVar.f74493m.getF87262a();
                    j4 = 25;
                    i11 = dVar.z;
                    i12 = dVar.D;
                    j5 = 28;
                    aVar2 = (in.swiggy.android.listingkit.model.a) dVar.s.getF87262a();
                    i13 = dVar.o;
                    i2 = dVar.H;
                    labelSpacing2 = (LabelSpacing) dVar.f74491k.getF87262a();
                    z4 = dVar.f74487g;
                    str3 = dVar.A;
                    SearchLabel searchLabel2 = dVar.f74488h;
                    textColor2 = dVar.u;
                    eVar2 = (e) dVar.F.getF87262a();
                    textStyleV3 = dVar.w;
                    i9 = dVar.C;
                    searchLabel = searchLabel2;
                } else {
                    j3 = 26;
                    j4 = 25;
                    j5 = 28;
                    searchLabel = null;
                    textColor2 = null;
                    str3 = null;
                    i10 = 0;
                    textStyle = null;
                    labelSpacing = null;
                    i11 = 0;
                    i12 = 0;
                    aVar2 = null;
                    i13 = 0;
                    z4 = false;
                    i2 = 0;
                    labelSpacing2 = null;
                    i9 = 0;
                    eVar2 = null;
                    textStyleV3 = null;
                }
                if (labelSpacing != null) {
                    bottom = labelSpacing.getBottom();
                    top = labelSpacing.getTop();
                    right2 = labelSpacing.getRight();
                    left = labelSpacing.getLeft();
                } else {
                    left = 0.0f;
                    bottom = 0.0f;
                    top = 0.0f;
                    right2 = 0.0f;
                }
                if (labelSpacing2 != null) {
                    top2 = labelSpacing2.getTop();
                    left2 = labelSpacing2.getLeft();
                    right = labelSpacing2.getRight();
                    bottom2 = labelSpacing2.getBottom();
                } else {
                    bottom2 = 0.0f;
                    left2 = 0.0f;
                    right = 0.0f;
                }
                text = searchLabel != null ? searchLabel.getText() : null;
            } else {
                j2 = j2;
                j9 = 24;
                j3 = 26;
                j4 = 25;
                j5 = 28;
                left = 0.0f;
                bottom2 = 0.0f;
                bottom = 0.0f;
                top = 0.0f;
                right2 = 0.0f;
                left2 = 0.0f;
                right = 0.0f;
                text = null;
                textColor2 = null;
                str3 = null;
                i10 = 0;
                textStyle = null;
                i11 = 0;
                i12 = 0;
                aVar2 = null;
                i13 = 0;
                z4 = false;
                i2 = 0;
                i9 = 0;
                eVar2 = null;
                textStyleV3 = null;
            }
            if ((j2 & j5) != 0) {
                str2 = text;
                if (dVar != null) {
                    z3 = dVar.n;
                    observableBoolean = dVar.G;
                } else {
                    observableBoolean = null;
                    z3 = false;
                }
                textColor = textColor2;
                R(2, observableBoolean);
                if (j10 != 0) {
                    j2 |= z3 ? 64L : 32L;
                }
                if ((j2 & j9) != 0) {
                    i14 = z3 ? 1 : 8388611;
                } else {
                    i14 = 0;
                }
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                    long j11 = j2;
                    i8 = i14;
                    j7 = j11;
                } else {
                    long j12 = j2;
                    i8 = i14;
                    j7 = j12;
                    z2 = false;
                }
            } else {
                str2 = text;
                textColor = textColor2;
                j7 = j2;
                z2 = false;
                i8 = 0;
                z3 = false;
            }
            long j13 = j7;
            if ((j7 & j4) != 0) {
                ObservableField observableField = dVar != null ? dVar.r : null;
                R(0, observableField);
                iF = z.F(observableField != null ? (Integer) observableField.e() : null);
            } else {
                iF = 0;
            }
            if ((j13 & j3) == 0) {
                eVar = eVar2;
                str = null;
            } else {
                ObservableField observableField2 = dVar != null ? dVar.E : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    eVar = eVar2;
                    str = (String) observableField2.e();
                } else {
                    eVar = eVar2;
                    str = null;
                }
            }
            i4 = iF;
            i6 = i11;
            f3 = top;
            f2 = left2;
            i7 = i12;
            f4 = left;
            textStyleV2 = textStyleV3;
            i5 = i10;
            aVar = aVar2;
            f5 = bottom2;
            i3 = i13;
            f6 = top2;
            z = z4;
            f7 = right2;
            j6 = j13;
        } else {
            j9 = 24;
            j3 = 26;
            j4 = 25;
            j5 = 28;
            right = 0.0f;
            f2 = 0.0f;
            f3 = 0.0f;
            f4 = 0.0f;
            f5 = 0.0f;
            f6 = 0.0f;
            f7 = 0.0f;
            bottom = 0.0f;
            j6 = j2;
            i2 = 0;
            eVar = null;
            aVar = null;
            textColor = null;
            textStyle = null;
            textStyleV2 = null;
            i3 = 0;
            z = false;
            z2 = false;
            i4 = 0;
            str = null;
            str2 = null;
            str3 = null;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 0;
            z3 = false;
        }
        if ((j6 & j9) != 0) {
            float f8 = bottom;
            m.i0(this.w, f2);
            m.j0(this.w, f6);
            m.f0(this.w, right);
            m.e0(this.w, f5);
            in.swiggy.android.widgetlist.menufooter.di.a.O(this.w, aVar);
            u.k(this.x, i3);
            this.y.setMaxLines(i2);
            in.swiggy.android.restaurantlistingpage.repeatitems.e.H(this.y, eVar);
            this.y.setTextColor(textColor);
            DlsTextView dlsTextView = this.y;
            dlsTextView.getClass();
            if (textStyleV2 != null) {
                dlsTextView.setTextStyleV2(textStyleV2);
            } else if (textStyle != null) {
                dlsTextView.setTextStyle(textStyle);
            }
            v.E(this.z, f4);
            v.F(this.z, f3);
            v.B(this.z, f7);
            v.A(this.z, f8);
            c.j0(this.z, i8);
            View view = this.A;
            view.getClass();
            if (z) {
                TypedArray typedArrayObtainStyledAttributes = view.getContext().getTheme().obtainStyledAttributes(new int[]{f.dividerColor});
                typedArrayObtainStyledAttributes.getClass();
                int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{color, 16777215 & color}));
                typedArrayObtainStyledAttributes.recycle();
            }
            m.d(this.B, i9);
            u.k(this.B, i7);
            int i15 = i6;
            androidx.compose.foundation.text.contextmenu.internal.z.U(this.C, i15);
            androidx.compose.foundation.text.contextmenu.internal.z.R(this.C, i15);
            m.d(this.C, i5);
            androidx.compose.foundation.text.contextmenu.internal.z.D(this.C, str3);
            if (z.p >= 4) {
                this.y.setContentDescription(str2);
            }
        }
        if ((j6 & 16) != 0) {
            c.Q(this.w, true);
        }
        if ((j6 & j4) != 0) {
            m.X(this.x, i4);
        }
        if ((j6 & j3) != 0) {
            c.W(this.y, str, null, null, null, null);
        }
        if ((j6 & j5) != 0) {
            in.swiggy.android.widgetlist.menufooter.di.a.Q(this.A, z3, z2);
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
            this.E = 16L;
        }
        C();
    }
}
