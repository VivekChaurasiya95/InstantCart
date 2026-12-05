package in.swiggy.android.databinding;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.searchsuggestion.utils.NudgeCategory;
import in.swiggy.android.view.SwiggyRoundImageView;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class m1 extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final DlsTextView A;
    public final DlsTextView B;
    public in.swiggy.android.searchsuggestion.y C;
    public long D;
    public final DLSLottieAnimationView w;
    public final ConstraintLayout x;
    public final View y;
    public final SwiggyRoundImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.layout_suggestion_data, 6);
        sparseIntArray.put(in.swiggy.android.s.layout_category_data, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(androidx.databinding.g gVar, View view) {
        super(8, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, null, E);
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        View view2 = (View) objArrX[1];
        SwiggyRoundImageView swiggyRoundImageView = (SwiggyRoundImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = dLSLottieAnimationView;
        this.x = constraintLayout;
        this.y = view2;
        this.z = swiggyRoundImageView;
        this.A = dlsTextView;
        this.B = dlsTextView2;
        this.D = -1L;
        dLSLottieAnimationView.setTag(null);
        constraintLayout.setTag(null);
        view2.setTag(null);
        swiggyRoundImageView.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.D |= 128;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.C = (in.swiggy.android.searchsuggestion.y) obj;
        synchronized (this) {
            this.D |= 256;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    /* JADX WARN: Code duplicated, block: B:84:0x0118  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        Drawable drawable;
        String str;
        String str2;
        String str3;
        TextColor textColor;
        String str4;
        String str5;
        TextColor textColor2;
        int i2;
        int i3;
        int i4;
        int i5;
        ObservableField observableField;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.searchsuggestion.y yVar = this.C;
        if ((1023 & j2) != 0) {
            if ((j2 & 768) == 0 || yVar == null) {
                j3 = 896;
                str2 = null;
                str3 = null;
            } else {
                str2 = yVar.f64227k;
                j3 = 896;
                str3 = yVar.f64228l;
            }
            if ((j2 & 769) == 0) {
                textColor = null;
            } else {
                ObservableField observableField3 = yVar != null ? yVar.o : null;
                R(0, observableField3);
                if (observableField3 != null) {
                    textColor = (TextColor) observableField3.e();
                } else {
                    textColor = null;
                }
            }
            if ((j2 & 770) != 0) {
                j4 = 832;
                if (yVar != null) {
                    observableField2 = yVar.B;
                    str5 = yVar.C;
                } else {
                    observableField2 = null;
                    str5 = null;
                }
                R(1, observableField2);
                str4 = observableField2 != null ? (String) observableField2.e() : null;
            } else {
                j4 = 832;
                str4 = null;
                str5 = null;
            }
            if ((j2 & 804) != 0) {
                j5 = 784;
                if (yVar != null) {
                    observableInt = yVar.p;
                    observableInt2 = yVar.q;
                } else {
                    observableInt = null;
                    observableInt2 = null;
                }
                j6 = 776;
                R(2, observableInt);
                R(5, observableInt2);
                i3 = observableInt != null ? observableInt.b : 0;
                i4 = observableInt2 != null ? observableInt2.b : 0;
            } else {
                j5 = 784;
                j6 = 776;
                i3 = 0;
                i4 = 0;
            }
            if ((j2 & j6) == 0) {
                i5 = 0;
            } else {
                ObservableInt observableInt3 = yVar != null ? yVar.t : null;
                R(3, observableInt3);
                if (observableInt3 != null) {
                    i5 = observableInt3.b;
                } else {
                    i5 = 0;
                }
            }
            if ((j2 & j5) != 0) {
                if (yVar != null) {
                    observableField = yVar.v;
                    drawable = (Drawable) yVar.s.getF87262a();
                } else {
                    drawable = null;
                    observableField = null;
                }
                R(4, observableField);
                str = observableField != null ? (String) observableField.e() : null;
            } else {
                drawable = null;
                str = null;
            }
            if ((j2 & j4) == 0) {
                textColor2 = null;
            } else {
                ObservableField observableField4 = yVar != null ? yVar.n : null;
                R(6, observableField4);
                if (observableField4 != null) {
                    textColor2 = (TextColor) observableField4.e();
                } else {
                    textColor2 = null;
                }
            }
            if ((j2 & j3) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt4 = yVar != null ? yVar.u : null;
                R(7, observableInt4);
                if (observableInt4 != null) {
                    i2 = observableInt4.b;
                } else {
                    i2 = 0;
                }
            }
        } else {
            j3 = 896;
            j4 = 832;
            j5 = 784;
            j6 = 776;
            drawable = null;
            str = null;
            str2 = null;
            str3 = null;
            textColor = null;
            str4 = null;
            str5 = null;
            textColor2 = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        if ((j2 & 770) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.y(str4, this.w, str5);
        }
        if ((512 & j2) != 0) {
            ConstraintLayout constraintLayout = this.x;
            com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(in.swiggy.android.mxn.n.action_select), null, null, null, null);
        }
        if ((j2 & 804) != 0) {
            View view = this.y;
            view.getClass();
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.RIGHT_LEFT, new int[]{i3, i3});
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(i4);
            view.setBackground(gradientDrawable);
        }
        if ((j2 & j6) != 0) {
            SwiggyRoundImageView swiggyRoundImageView = this.z;
            swiggyRoundImageView.getClass();
            if (i5 != 0) {
                swiggyRoundImageView.setBackground(swiggyRoundImageView.getContext().getDrawable(i5));
            }
        }
        if ((j2 & j3) != 0) {
            this.z.setCornerRadius(i2);
        }
        if ((j2 & j5) != 0) {
            com.google.android.play.core.splitinstall.l.J(this.z, str, drawable, BucketKey$BucketKeyValue.AGGRESSIVE);
        }
        if ((j2 & 769) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.A, textColor);
        }
        if ((j2 & 768) != 0) {
            DlsTextView dlsTextView = this.A;
            dlsTextView.getClass();
            str3.getClass();
            NudgeCategory.Companion.getClass();
            String string = in.swiggy.android.searchsuggestion.b.f64162a[in.swiggy.android.searchsuggestion.utils.a.a(str3).ordinal()] == 1 ? dlsTextView.getContext().getString(in.swiggy.android.searchsuggestion.l.nudge_card_text_dineout, str3) : dlsTextView.getContext().getString(in.swiggy.android.searchsuggestion.l.nudge_card_text_im, str3);
            string.getClass();
            SpannableString spannableString = new SpannableString(string);
            TextAppearanceSpan textAppearanceSpan = new TextAppearanceSpan(dlsTextView.getContext(), in.swiggy.android.dls.q.TextAppearance_Swiggy_Body3_Bold);
            int iR = StringsKt.R(string, str3, 0, false, 6);
            spannableString.setSpan(textAppearanceSpan, iR, str3.length() + iR, 33);
            dlsTextView.setText(spannableString);
            this.B.setText(str2);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.n(this.B, textColor2);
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
            this.D = 512L;
        }
        C();
    }
}
