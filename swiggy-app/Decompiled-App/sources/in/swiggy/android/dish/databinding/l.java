package in.swiggy.android.dish.databinding;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.instamart_tooltip_kit.l1;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends androidx.databinding.z {
    public static final SparseIntArray D;
    public in.swiggy.android.dish.dishviewmodels.r0 A;
    public final ConstraintLayout B;
    public long C;
    public final View w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.divider, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, D);
        View view2 = (View) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        this.w = view2;
        this.x = appCompatImageView;
        this.y = dlsTextView;
        this.z = dlsTextView2;
        this.C = -1L;
        appCompatImageView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.dish.dishviewmodels.r0) obj;
        synchronized (this) {
            this.C |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x0154  */
    /* JADX WARN: Code duplicated, block: B:61:0x015e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0169  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        String str;
        String str2;
        TextColor textColor;
        int i6;
        TextColor textColor2;
        boolean z2;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        ArrayList arrayList;
        l1 l1Var;
        TextColor textColor3;
        String str3;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.r0 r0Var = this.A;
        long j6 = 12;
        if ((15 & j2) != 0) {
            if ((j2 & 12) != 0) {
                z = r0Var != null;
                j3 = 0;
                if (r0Var != null) {
                    i2 = r0Var.f43678g;
                    i3 = r0Var.f43681j;
                    j4 = 14;
                    i4 = r0Var.f43676e;
                    i5 = r0Var.f43683l;
                    j5 = 13;
                    textColor3 = r0Var.f43677f;
                    str2 = r0Var.f43680i;
                    j6 = 12;
                    textColor = r0Var.f43675d;
                    i6 = r0Var.f43679h;
                } else {
                    j4 = 14;
                    j5 = 13;
                    i2 = 0;
                    i3 = 0;
                    i4 = 0;
                }
                if ((j2 & j5) == j3) {
                    str3 = null;
                } else {
                    if (r0Var != null) {
                        observableField = r0Var.f43682k;
                    } else {
                        observableField = null;
                    }
                    R(0, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.e();
                    } else {
                        str3 = null;
                    }
                }
                if ((j2 & j4) != j3) {
                    if (r0Var != null) {
                        observableBoolean = r0Var.f43674c;
                    } else {
                        observableBoolean = null;
                    }
                    R(1, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                        String str4 = str3;
                        textColor2 = textColor3;
                        str = str4;
                    }
                    if ((j2 & j6) != j3) {
                        AppCompatImageView appCompatImageView = this.x;
                        appCompatImageView.getClass();
                        TypedArray typedArrayObtainStyledAttributes = appCompatImageView.getContext().getTheme().obtainStyledAttributes(new int[]{i4});
                        typedArrayObtainStyledAttributes.getClass();
                        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
                        typedArrayObtainStyledAttributes.recycle();
                        appCompatImageView.setImageTintList(ColorStateList.valueOf(color));
                        com.facebook.appevents.c.z0(this.B, z);
                        constraintLayout = this.B;
                        constraintLayout.getClass();
                        if (r0Var != null) {
                            arrayList = new ArrayList();
                            if (!r0Var.b.b) {
                                arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.VALUESAVER, new in.swiggy.android.dish.dishviewmodels.h(constraintLayout, 1)));
                            }
                            l1Var = r0Var.f43673a;
                            if (l1Var != null) {
                                l1Var.a(arrayList);
                            }
                        } else {
                            str = str;
                        }
                        constraintLayout2 = this.B;
                        constraintLayout2.getClass();
                        if (i2 != 0 && i6 != 0 && i3 != 0) {
                            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{constraintLayout2.getContext().getColor(i2), constraintLayout2.getContext().getColor(i6)});
                            gradientDrawable.setCornerRadius(constraintLayout2.getResources().getDimensionPixelSize(i3));
                            constraintLayout2.setBackground(gradientDrawable);
                        }
                        com.facebook.appevents.c.e0(this.y, textColor2);
                        com.bumptech.glide.d.y0(this.z, str2);
                        com.facebook.appevents.c.e0(this.z, textColor);
                        kotlin.jvm.internal.m.i0(this.z, i5);
                    } else {
                        str = str;
                    }
                    if ((j2 & j4) != j3) {
                        com.facebook.appevents.c.z0(this.x, z2);
                    }
                    if ((j2 & j5) != j3) {
                        com.bumptech.glide.d.y0(this.y, str);
                    }
                }
                String str5 = str3;
                textColor2 = textColor3;
                str = str5;
            } else {
                j3 = 0;
                j4 = 14;
                j5 = 13;
                i2 = 0;
                i3 = 0;
                z = false;
                i4 = 0;
            }
            i5 = i4;
            i6 = i5;
            textColor3 = null;
            str2 = null;
            textColor = null;
            if ((j2 & j5) == j3) {
                str3 = null;
            } else {
                if (r0Var != null) {
                    observableField = r0Var.f43682k;
                } else {
                    observableField = null;
                }
                R(0, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & j4) != j3) {
                if (r0Var != null) {
                    observableBoolean = r0Var.f43674c;
                } else {
                    observableBoolean = null;
                }
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                    String str6 = str3;
                    textColor2 = textColor3;
                    str = str6;
                }
                if ((j2 & j6) != j3) {
                    AppCompatImageView appCompatImageView2 = this.x;
                    appCompatImageView2.getClass();
                    TypedArray typedArrayObtainStyledAttributes2 = appCompatImageView2.getContext().getTheme().obtainStyledAttributes(new int[]{i4});
                    typedArrayObtainStyledAttributes2.getClass();
                    int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
                    typedArrayObtainStyledAttributes2.recycle();
                    appCompatImageView2.setImageTintList(ColorStateList.valueOf(color2));
                    com.facebook.appevents.c.z0(this.B, z);
                    constraintLayout = this.B;
                    constraintLayout.getClass();
                    if (r0Var != null) {
                        arrayList = new ArrayList();
                        if (!r0Var.b.b) {
                            arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.VALUESAVER, new in.swiggy.android.dish.dishviewmodels.h(constraintLayout, 1)));
                        }
                        l1Var = r0Var.f43673a;
                        if (l1Var != null) {
                            l1Var.a(arrayList);
                        }
                    } else {
                        str = str;
                    }
                    constraintLayout2 = this.B;
                    constraintLayout2.getClass();
                    if (i2 != 0) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{constraintLayout2.getContext().getColor(i2), constraintLayout2.getContext().getColor(i6)});
                        gradientDrawable2.setCornerRadius(constraintLayout2.getResources().getDimensionPixelSize(i3));
                        constraintLayout2.setBackground(gradientDrawable2);
                    }
                    com.facebook.appevents.c.e0(this.y, textColor2);
                    com.bumptech.glide.d.y0(this.z, str2);
                    com.facebook.appevents.c.e0(this.z, textColor);
                    kotlin.jvm.internal.m.i0(this.z, i5);
                } else {
                    str = str;
                }
                if ((j2 & j4) != j3) {
                    com.facebook.appevents.c.z0(this.x, z2);
                }
                if ((j2 & j5) != j3) {
                    com.bumptech.glide.d.y0(this.y, str);
                }
            }
            String str7 = str3;
            textColor2 = textColor3;
            str = str7;
        } else {
            j3 = 0;
            j6 = 12;
            j4 = 14;
            j5 = 13;
            i2 = 0;
            i3 = 0;
            z = false;
            i4 = 0;
            i5 = 0;
            str = null;
            str2 = null;
            textColor = null;
            i6 = 0;
            textColor2 = null;
        }
        z2 = false;
        if ((j2 & j6) != j3) {
            AppCompatImageView appCompatImageView3 = this.x;
            appCompatImageView3.getClass();
            TypedArray typedArrayObtainStyledAttributes3 = appCompatImageView3.getContext().getTheme().obtainStyledAttributes(new int[]{i4});
            typedArrayObtainStyledAttributes3.getClass();
            int color3 = typedArrayObtainStyledAttributes3.getColor(0, 0);
            typedArrayObtainStyledAttributes3.recycle();
            appCompatImageView3.setImageTintList(ColorStateList.valueOf(color3));
            com.facebook.appevents.c.z0(this.B, z);
            constraintLayout = this.B;
            constraintLayout.getClass();
            if (r0Var != null) {
                arrayList = new ArrayList();
                if (!r0Var.b.b) {
                    arrayList.add(new in.swiggy.dls.im.componentkit.items.tooltip.e(CKToolTipType.VALUESAVER, new in.swiggy.android.dish.dishviewmodels.h(constraintLayout, 1)));
                }
                l1Var = r0Var.f43673a;
                if (l1Var != null) {
                    l1Var.a(arrayList);
                }
            } else {
                str = str;
            }
            constraintLayout2 = this.B;
            constraintLayout2.getClass();
            if (i2 != 0) {
                GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{constraintLayout2.getContext().getColor(i2), constraintLayout2.getContext().getColor(i6)});
                gradientDrawable3.setCornerRadius(constraintLayout2.getResources().getDimensionPixelSize(i3));
                constraintLayout2.setBackground(gradientDrawable3);
            }
            com.facebook.appevents.c.e0(this.y, textColor2);
            com.bumptech.glide.d.y0(this.z, str2);
            com.facebook.appevents.c.e0(this.z, textColor);
            kotlin.jvm.internal.m.i0(this.z, i5);
        } else {
            str = str;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.x, z2);
        }
        if ((j2 & j5) != j3) {
            com.bumptech.glide.d.y0(this.y, str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 8L;
        }
        C();
    }
}
