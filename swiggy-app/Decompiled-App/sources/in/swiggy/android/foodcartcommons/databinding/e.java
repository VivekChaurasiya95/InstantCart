package in.swiggy.android.foodcartcommons.databinding;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.view.SwiggyRoundImageView;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public static final androidx.work.impl.model.z I;
    public final LinearLayout A;
    public final DlsTextView B;
    public final SwiggyRoundImageView C;
    public final DlsTextView D;
    public k0 E;
    public b F;
    public b G;
    public long H;
    public final d w;
    public final c x;
    public final ConstraintLayout y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        I = zVar;
        zVar.Q(0, new String[]{"item_cart_crouton_checkout_view_toing", "item_cart_crouton_delete_view"}, new int[]{6, 7}, new int[]{in.swiggy.android.foodcartcommons.d.item_cart_crouton_checkout_view_toing, in.swiggy.android.foodcartcommons.d.item_cart_crouton_delete_view});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = z.x(gVar, view, 8, I, null);
        d dVar = (d) objArrX[7];
        c cVar = (c) objArrX[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
        SwiggyRoundImageView swiggyRoundImageView = (SwiggyRoundImageView) objArrX[3];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[4];
        this.w = dVar;
        this.x = cVar;
        this.y = constraintLayout;
        this.z = dlsTextView;
        this.A = linearLayout;
        this.B = dlsTextView2;
        this.C = swiggyRoundImageView;
        this.D = dlsTextView3;
        this.H = -1L;
        if (dVar != null) {
            dVar.f10148k = this;
        }
        if (cVar != null) {
            cVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        linearLayout.setTag(null);
        dlsTextView2.setTag(null);
        swiggyRoundImageView.setTag(null);
        dlsTextView3.setTag(null);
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4096;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.E = (k0) obj;
        synchronized (this) {
            this.H |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:135:0x01f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:139:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:142:0x0204  */
    /* JADX WARN: Code duplicated, block: B:143:0x021d  */
    /* JADX WARN: Code duplicated, block: B:150:0x0231  */
    /* JADX WARN: Code duplicated, block: B:153:0x023e  */
    /* JADX WARN: Code duplicated, block: B:161:0x0283  */
    /* JADX WARN: Code duplicated, block: B:164:0x028e  */
    /* JADX WARN: Code duplicated, block: B:167:0x0299  */
    /* JADX WARN: Code duplicated, block: B:170:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x010a  */
    /* JADX WARN: Code duplicated, block: B:73:0x010d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0116  */
    /* JADX WARN: Code duplicated, block: B:77:0x011d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0127  */
    /* JADX WARN: Code duplicated, block: B:83:0x012c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0136  */
    /* JADX WARN: Code duplicated, block: B:87:0x013d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    /* JADX WARN: Code duplicated, block: B:93:0x014c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0155  */
    /* JADX WARN: Code duplicated, block: B:97:0x016a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        b bVar;
        String str;
        SpannableString spannableString;
        b bVar2;
        String str2;
        String str3;
        Drawable drawable;
        String str4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        long j8;
        boolean z7;
        boolean z8;
        long j9;
        boolean z9;
        boolean z10;
        String str5;
        Drawable drawable2;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        String str6;
        boolean z15;
        b bVar3;
        b bVar4;
        String str7;
        String str8;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        ObservableBoolean observableBoolean3;
        ObservableField observableField4;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        k0 k0Var = this.E;
        if ((32575 & j2) != 0) {
            if ((j2 & 24577) != 0) {
                if (k0Var != null) {
                    observableField4 = k0Var.l2;
                    j3 = 28672;
                    drawable2 = (Drawable) k0Var.w2.getF87262a();
                } else {
                    j3 = 28672;
                    observableField4 = null;
                    drawable2 = null;
                }
                R(0, observableField4);
                str5 = observableField4 != null ? (String) observableField4.e() : null;
            } else {
                j3 = 28672;
                str5 = null;
                drawable2 = null;
            }
            long j10 = j2 & 26138;
            if (j10 != 0) {
                if (k0Var != null) {
                    z11 = k0Var.f49387e;
                    j4 = 26624;
                    observableBoolean = k0Var.c1;
                    observableBoolean2 = k0Var.k2;
                    j5 = 24832;
                    observableBoolean3 = k0Var.m2;
                } else {
                    j4 = 26624;
                    j5 = 24832;
                    observableBoolean = null;
                    observableBoolean2 = null;
                    observableBoolean3 = null;
                    z11 = false;
                }
                R(4, observableBoolean);
                R(9, observableBoolean2);
                R(10, observableBoolean3);
                z13 = observableBoolean != null ? observableBoolean.b : false;
                z14 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j10 != 0) {
                    j2 = z14 ? j2 | 65536 : j2 | 32768;
                }
                z12 = observableBoolean3 != null ? observableBoolean3.b : false;
            } else {
                j4 = 26624;
                j5 = 24832;
                z11 = false;
                z12 = false;
                z13 = false;
                z14 = false;
            }
            if ((j2 & 24580) == 0) {
                str6 = null;
            } else {
                ObservableField observableField5 = k0Var != null ? k0Var.h2 : null;
                R(2, observableField5);
                if (observableField5 != null) {
                    str6 = (String) observableField5.e();
                } else {
                    str6 = null;
                }
            }
            if ((j2 & 24608) != 0) {
                j6 = 24576;
                ObservableBoolean observableBoolean4 = k0Var != null ? k0Var.j2 : null;
                R(5, observableBoolean4);
                z15 = observableBoolean4 != null ? observableBoolean4.b : false;
                if ((j2 & j6) != 0 || k0Var == null) {
                    bVar3 = null;
                    bVar4 = null;
                } else {
                    bVar4 = this.F;
                    if (bVar4 == null) {
                        bVar4 = new b(3);
                        this.F = bVar4;
                    }
                    bVar4.b = k0Var;
                    bVar3 = this.G;
                    if (bVar3 == null) {
                        bVar3 = new b(2);
                        this.G = bVar3;
                    }
                    bVar3.b = k0Var;
                }
                if ((j2 & j5) == 0) {
                    str7 = null;
                } else {
                    if (k0Var != null) {
                        observableField3 = k0Var.o2;
                    } else {
                        observableField3 = null;
                    }
                    R(8, observableField3);
                    if (observableField3 != null) {
                        str7 = (String) observableField3.e();
                    } else {
                        str7 = null;
                    }
                }
                if ((j2 & j4) != 0) {
                    if (k0Var != null) {
                        observableField2 = k0Var.n2;
                    } else {
                        observableField2 = null;
                    }
                    j7 = j2;
                    R(11, observableField2);
                    if (observableField2 != null) {
                        str8 = (String) observableField2.e();
                    }
                    if ((j7 & j3) == 0) {
                        b bVar5 = bVar3;
                        str = str8;
                        bVar = bVar4;
                        z5 = z15;
                        str4 = str6;
                        z3 = z13;
                        drawable = drawable2;
                        str2 = str5;
                        bVar2 = bVar5;
                        z4 = z14;
                        z2 = z12;
                        str3 = str7;
                        z = z11;
                        spannableString = null;
                    } else {
                        if (k0Var != null) {
                            observableField = k0Var.i2;
                        } else {
                            observableField = null;
                        }
                        R(12, observableField);
                        if (observableField != null) {
                            b bVar6 = bVar3;
                            str = str8;
                            bVar = bVar4;
                            z5 = z15;
                            str4 = str6;
                            z3 = z13;
                            drawable = drawable2;
                            str2 = str5;
                            bVar2 = bVar6;
                            z4 = z14;
                            z2 = z12;
                            str3 = str7;
                            z = z11;
                            spannableString = (SpannableString) observableField.e();
                        } else {
                            b bVar7 = bVar3;
                            str = str8;
                            bVar = bVar4;
                            z5 = z15;
                            str4 = str6;
                            z3 = z13;
                            drawable = drawable2;
                            str2 = str5;
                            bVar2 = bVar7;
                            z4 = z14;
                            z2 = z12;
                            str3 = str7;
                            z = z11;
                            spannableString = null;
                        }
                    }
                } else {
                    j7 = j2;
                }
                str8 = null;
                if ((j7 & j3) == 0) {
                    b bVar8 = bVar3;
                    str = str8;
                    bVar = bVar4;
                    z5 = z15;
                    str4 = str6;
                    z3 = z13;
                    drawable = drawable2;
                    str2 = str5;
                    bVar2 = bVar8;
                    z4 = z14;
                    z2 = z12;
                    str3 = str7;
                    z = z11;
                    spannableString = null;
                } else {
                    if (k0Var != null) {
                        observableField = k0Var.i2;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        b bVar9 = bVar3;
                        str = str8;
                        bVar = bVar4;
                        z5 = z15;
                        str4 = str6;
                        z3 = z13;
                        drawable = drawable2;
                        str2 = str5;
                        bVar2 = bVar9;
                        z4 = z14;
                        z2 = z12;
                        str3 = str7;
                        z = z11;
                        spannableString = (SpannableString) observableField.e();
                    } else {
                        b bVar10 = bVar3;
                        str = str8;
                        bVar = bVar4;
                        z5 = z15;
                        str4 = str6;
                        z3 = z13;
                        drawable = drawable2;
                        str2 = str5;
                        bVar2 = bVar10;
                        z4 = z14;
                        z2 = z12;
                        str3 = str7;
                        z = z11;
                        spannableString = null;
                    }
                }
            } else {
                j6 = 24576;
            }
            if ((j2 & j6) != 0) {
                bVar3 = null;
                bVar4 = null;
            } else {
                bVar3 = null;
                bVar4 = null;
            }
            if ((j2 & j5) == 0) {
                str7 = null;
            } else {
                if (k0Var != null) {
                    observableField3 = k0Var.o2;
                } else {
                    observableField3 = null;
                }
                R(8, observableField3);
                if (observableField3 != null) {
                    str7 = (String) observableField3.e();
                } else {
                    str7 = null;
                }
            }
            if ((j2 & j4) != 0) {
                if (k0Var != null) {
                    observableField2 = k0Var.n2;
                } else {
                    observableField2 = null;
                }
                j7 = j2;
                R(11, observableField2);
                if (observableField2 != null) {
                    str8 = (String) observableField2.e();
                }
                if ((j7 & j3) == 0) {
                    b bVar11 = bVar3;
                    str = str8;
                    bVar = bVar4;
                    z5 = z15;
                    str4 = str6;
                    z3 = z13;
                    drawable = drawable2;
                    str2 = str5;
                    bVar2 = bVar11;
                    z4 = z14;
                    z2 = z12;
                    str3 = str7;
                    z = z11;
                    spannableString = null;
                } else {
                    if (k0Var != null) {
                        observableField = k0Var.i2;
                    } else {
                        observableField = null;
                    }
                    R(12, observableField);
                    if (observableField != null) {
                        b bVar12 = bVar3;
                        str = str8;
                        bVar = bVar4;
                        z5 = z15;
                        str4 = str6;
                        z3 = z13;
                        drawable = drawable2;
                        str2 = str5;
                        bVar2 = bVar12;
                        z4 = z14;
                        z2 = z12;
                        str3 = str7;
                        z = z11;
                        spannableString = (SpannableString) observableField.e();
                    } else {
                        b bVar13 = bVar3;
                        str = str8;
                        bVar = bVar4;
                        z5 = z15;
                        str4 = str6;
                        z3 = z13;
                        drawable = drawable2;
                        str2 = str5;
                        bVar2 = bVar13;
                        z4 = z14;
                        z2 = z12;
                        str3 = str7;
                        z = z11;
                        spannableString = null;
                    }
                }
            } else {
                j7 = j2;
            }
            str8 = null;
            if ((j7 & j3) == 0) {
                b bVar14 = bVar3;
                str = str8;
                bVar = bVar4;
                z5 = z15;
                str4 = str6;
                z3 = z13;
                drawable = drawable2;
                str2 = str5;
                bVar2 = bVar14;
                z4 = z14;
                z2 = z12;
                str3 = str7;
                z = z11;
                spannableString = null;
            } else {
                if (k0Var != null) {
                    observableField = k0Var.i2;
                } else {
                    observableField = null;
                }
                R(12, observableField);
                if (observableField != null) {
                    b bVar15 = bVar3;
                    str = str8;
                    bVar = bVar4;
                    z5 = z15;
                    str4 = str6;
                    z3 = z13;
                    drawable = drawable2;
                    str2 = str5;
                    bVar2 = bVar15;
                    z4 = z14;
                    z2 = z12;
                    str3 = str7;
                    z = z11;
                    spannableString = (SpannableString) observableField.e();
                } else {
                    b bVar16 = bVar3;
                    str = str8;
                    bVar = bVar4;
                    z5 = z15;
                    str4 = str6;
                    z3 = z13;
                    drawable = drawable2;
                    str2 = str5;
                    bVar2 = bVar16;
                    z4 = z14;
                    z2 = z12;
                    str3 = str7;
                    z = z11;
                    spannableString = null;
                }
            }
        } else {
            j3 = 28672;
            j4 = 26624;
            j5 = 24832;
            j6 = 24576;
            j7 = j2;
            bVar = null;
            str = null;
            spannableString = null;
            bVar2 = null;
            str2 = null;
            str3 = null;
            drawable = null;
            str4 = null;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            z5 = false;
        }
        if ((j7 & 65536) != 0) {
            ObservableBoolean observableBoolean5 = k0Var != null ? k0Var.K : null;
            R(1, observableBoolean5);
            z6 = !(observableBoolean5 != null ? observableBoolean5.b : false);
        } else {
            z6 = false;
        }
        long j11 = j7 & 26138;
        if (j11 != 0) {
            if (!z4) {
                z6 = false;
            }
            if (j11 != 0) {
                j8 = z6 ? j7 | 262144 : j7 | 131072;
            } else {
                j8 = j7;
            }
        } else {
            j8 = j7;
            z6 = false;
        }
        if ((j8 & 262144) != 0) {
            ObservableBoolean observableBoolean6 = k0Var != null ? k0Var.B2 : null;
            z7 = z6;
            R(3, observableBoolean6);
            z8 = observableBoolean6 != null ? observableBoolean6.b : false;
            j9 = j8 & 26138;
            if (j9 != 0) {
                if (z7) {
                    z10 = z8;
                } else {
                    z10 = false;
                }
                z9 = z10;
            } else {
                z9 = false;
            }
            if ((j8 & j6) != 0) {
                this.w.Z(k0Var);
                this.x.Z(k0Var);
                androidx.transition.h.S(this.y, Haptic.Weak, bVar);
                com.facebook.appevents.c.o0(this.z, bVar2);
            }
            if ((j8 & j5) != 0 && z.p >= 4) {
                this.y.setContentDescription(str3);
            }
            if (j9 != 0) {
                in.swiggy.android.feature.egregiouscart.d.g(this.y, z9, z2, z, z3);
            }
            if ((j8 & 16384) != 0) {
                ConstraintLayout constraintLayout = this.y;
                com.facebook.appevents.c.W(constraintLayout, constraintLayout.getResources().getString(in.swiggy.android.foodcartcommons.f.accessibility_go_to_cart_page), null, null, null, null);
                com.facebook.appevents.cloudbridge.c.F(this.z);
                DlsTextView dlsTextView = this.z;
                com.facebook.appevents.c.W(dlsTextView, dlsTextView.getResources().getString(in.swiggy.android.foodcartcommons.f.action_go_to_menu_content_description), null, null, null, null);
            }
            if ((j8 & j4) != 0 && z.p >= 4) {
                this.z.setContentDescription(str);
            }
            if ((j8 & 24608) != 0) {
                com.facebook.appevents.c.z0(this.A, z5);
            }
            if ((j8 & j3) != 0) {
                com.bumptech.glide.d.y0(this.B, spannableString);
            }
            if ((j8 & 24577) != 0) {
                l.J(this.C, str2, drawable, BucketKey$BucketKeyValue.MODERATE_HIGH);
            }
            if ((j8 & 24580) != 0) {
                com.bumptech.glide.d.y0(this.D, str4);
            }
            this.x.h();
            this.w.h();
        }
        z7 = z6;
        j9 = j8 & 26138;
        if (j9 != 0) {
            if (z7) {
                z10 = z8;
            } else {
                z10 = false;
            }
            z9 = z10;
        } else {
            z9 = false;
        }
        if ((j8 & j6) != 0) {
            this.w.Z(k0Var);
            this.x.Z(k0Var);
            androidx.transition.h.S(this.y, Haptic.Weak, bVar);
            com.facebook.appevents.c.o0(this.z, bVar2);
        }
        if ((j8 & j5) != 0) {
            this.y.setContentDescription(str3);
        }
        if (j9 != 0) {
            in.swiggy.android.feature.egregiouscart.d.g(this.y, z9, z2, z, z3);
        }
        if ((j8 & 16384) != 0) {
            ConstraintLayout constraintLayout2 = this.y;
            com.facebook.appevents.c.W(constraintLayout2, constraintLayout2.getResources().getString(in.swiggy.android.foodcartcommons.f.accessibility_go_to_cart_page), null, null, null, null);
            com.facebook.appevents.cloudbridge.c.F(this.z);
            DlsTextView dlsTextView2 = this.z;
            com.facebook.appevents.c.W(dlsTextView2, dlsTextView2.getResources().getString(in.swiggy.android.foodcartcommons.f.action_go_to_menu_content_description), null, null, null, null);
        }
        if ((j8 & j4) != 0) {
            this.z.setContentDescription(str);
        }
        if ((j8 & 24608) != 0) {
            com.facebook.appevents.c.z0(this.A, z5);
        }
        if ((j8 & j3) != 0) {
            com.bumptech.glide.d.y0(this.B, spannableString);
        }
        if ((j8 & 24577) != 0) {
            l.J(this.C, str2, drawable, BucketKey$BucketKeyValue.MODERATE_HIGH);
        }
        if ((j8 & 24580) != 0) {
            com.bumptech.glide.d.y0(this.D, str4);
        }
        this.x.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.x.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 16384L;
        }
        this.x.t();
        this.w.t();
        C();
    }
}
