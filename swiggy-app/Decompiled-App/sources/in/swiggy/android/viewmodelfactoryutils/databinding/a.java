package in.swiggy.android.viewmodelfactoryutils.databinding;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.b0;
import androidx.databinding.g;
import androidx.databinding.z;
import com.facebook.appevents.c;
import com.facebook.appevents.j;
import com.google.android.gms.common.wrappers.b;
import com.google.android.play.core.splitinstall.l;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.button.NormalButtonSize;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.f;
import in.swiggy.android.viewmodelfactoryutils.d;
import in.swiggy.android.viewmodelfactoryutils.i;
import in.swiggy.android.widget.multisizemxn.item.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.flow.c0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends z {
    public static final SparseIntArray J;
    public final DlsTextView A;
    public final ComposeView B;
    public final DlsTextView C;
    public d D;
    public Boolean E;
    public int F;
    public int G;
    public final ScrollView H;
    public long I;
    public final View w;
    public final NormalButton x;
    public final AppCompatImageView y;
    public final AppCompatImageView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(i.disc_error_container, 8);
        sparseIntArray.put(i.assets_bottom_barrier, 9);
        sparseIntArray.put(i.cta_container, 10);
        sparseIntArray.put(i.message_vertical_start_guideline, 11);
        sparseIntArray.put(i.message_vertical_end_guideline, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(9, view, gVar);
        Object[] objArrX = z.x(gVar, view, 13, null, J);
        View view2 = (View) objArrX[7];
        NormalButton normalButton = (NormalButton) objArrX[6];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[2];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        ComposeView composeView = (ComposeView) objArrX[5];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = view2;
        this.x = normalButton;
        this.y = appCompatImageView;
        this.z = appCompatImageView2;
        this.A = dlsTextView;
        this.B = composeView;
        this.C = dlsTextView2;
        this.I = -1L;
        view2.setTag(null);
        normalButton.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        ScrollView scrollView = (ScrollView) objArrX[0];
        this.H = scrollView;
        scrollView.setTag(null);
        dlsTextView.setTag(null);
        composeView.setTag(null);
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
                    this.I |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 256;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            a0((d) obj);
            return true;
        }
        if (23 == i2) {
            this.G = ((Integer) obj).intValue();
            synchronized (this) {
                this.I |= FileUtils.ONE_KB;
            }
            c(23);
            C();
            return true;
        }
        if (96 == i2) {
            Z((Boolean) obj);
            return true;
        }
        if (143 != i2) {
            return false;
        }
        this.F = ((Integer) obj).intValue();
        synchronized (this) {
            this.I |= 4096;
        }
        c(143);
        C();
        return true;
    }

    public final void Z(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.I |= 2048;
        }
        c(96);
        C();
    }

    public final void a0(d dVar) {
        this.D = dVar;
        synchronized (this) {
            this.I |= 512;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x014e  */
    /* JADX WARN: Code duplicated, block: B:104:0x015a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x015c  */
    /* JADX WARN: Code duplicated, block: B:107:0x0163  */
    /* JADX WARN: Code duplicated, block: B:110:0x016a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0182  */
    /* JADX WARN: Code duplicated, block: B:136:0x01ea A[PHI: r41
  0x01ea: PHI (r41v3 long) = (r41v2 long), (r41v5 long) binds: [B:126:0x01d1, B:133:0x01e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00df  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0101  */
    /* JADX WARN: Code duplicated, block: B:75:0x0108  */
    /* JADX WARN: Code duplicated, block: B:77:0x010b  */
    /* JADX WARN: Code duplicated, block: B:78:0x0110  */
    /* JADX WARN: Code duplicated, block: B:80:0x0114  */
    /* JADX WARN: Code duplicated, block: B:83:0x011e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0123  */
    /* JADX WARN: Code duplicated, block: B:88:0x012a  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0133  */
    /* JADX WARN: Code duplicated, block: B:95:0x013b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0142  */
    /* JADX WARN: Code duplicated, block: B:98:0x0145  */
    /* JADX WARN: Code duplicated, block: B:99:0x014a  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        long j3;
        long j4;
        long j5;
        boolean z2;
        boolean zIsEmpty;
        boolean z3;
        boolean z4;
        Function0 function0;
        int i2;
        String str;
        String str2;
        h hVar;
        in.swiggy.android.dls.imageloading.g gVar;
        String str3;
        c0 c0Var;
        boolean z5;
        String str4;
        boolean z6;
        int i3;
        int i4;
        c0 c0VarR3;
        in.swiggy.android.dls.imageloading.g gVar2;
        boolean z7;
        String str5;
        boolean z8;
        boolean z9;
        Function0 function1;
        String str6;
        String str7;
        ObservableBoolean observableBoolean;
        ObservableField observableField;
        boolean zIsEmpty2;
        ObservableField observableField2;
        boolean zIsEmpty3;
        ObservableField observableField3;
        boolean zIsEmpty4;
        ObservableInt observableInt;
        ObservableField observableField4;
        ObservableField observableField5;
        ObservableField observableField6;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        d dVar = this.D;
        int i5 = this.G;
        Boolean bool = this.E;
        int i6 = this.F;
        if ((9215 & j2) != 0) {
            if ((j2 & 8705) != 0) {
                c0VarR3 = dVar != null ? dVar.R3() : null;
                b0.a(this, 0, c0VarR3);
                if (c0VarR3 != null) {
                }
            } else {
                c0VarR3 = null;
            }
            if ((j2 & 8754) != 0) {
                if (dVar != null) {
                    observableField4 = dVar.f68379j;
                    j3 = 8960;
                    observableField5 = dVar.f68374e;
                    observableField6 = dVar.f68378i;
                } else {
                    j3 = 8960;
                    observableField4 = null;
                    observableField5 = null;
                    observableField6 = null;
                }
                R(1, observableField4);
                z = true;
                R(4, observableField5);
                R(5, observableField6);
                gVar2 = observableField4 != null ? (in.swiggy.android.dls.imageloading.g) observableField4.e() : null;
                str2 = observableField5 != null ? (String) observableField5.e() : null;
                hVar = observableField6 != null ? (h) observableField6.e() : null;
                if ((j2 & 8720) != 0) {
                    zIsEmpty = str2 != null ? str2.isEmpty() : false;
                    z7 = !zIsEmpty;
                }
                if ((j2 & 8708) != 0) {
                    j4 = 8832;
                    if (dVar != null) {
                        observableInt = dVar.f68373d;
                    } else {
                        observableInt = null;
                    }
                    R(2, observableInt);
                    i2 = observableInt != null ? observableInt.b : 0;
                    if ((j2 & 8712) != 0) {
                        if (dVar != null) {
                            observableField3 = dVar.f68375f;
                        } else {
                            observableField3 = null;
                        }
                        j5 = 8704;
                        R(3, observableField3);
                        if (observableField3 != null) {
                            str5 = (String) observableField3.e();
                        } else {
                            str5 = null;
                        }
                        if (str5 != null) {
                            zIsEmpty4 = str5.isEmpty();
                        } else {
                            zIsEmpty4 = false;
                        }
                        z8 = !zIsEmpty4;
                    } else {
                        j5 = 8704;
                        str5 = null;
                        z8 = false;
                    }
                    if ((j2 & 8768) != 0) {
                        if (dVar != null) {
                            observableField2 = dVar.f68376g;
                        } else {
                            observableField2 = null;
                        }
                        R(6, observableField2);
                        if (observableField2 != null) {
                            str3 = (String) observableField2.e();
                        } else {
                            str3 = null;
                        }
                        if (str3 != null) {
                            zIsEmpty3 = str3.isEmpty();
                        } else {
                            zIsEmpty3 = false;
                        }
                        z9 = !zIsEmpty3;
                    } else {
                        str3 = null;
                        z9 = false;
                    }
                    if ((j2 & j5) != 0 || dVar == null) {
                        function1 = null;
                    } else {
                        function1 = dVar.f68381l;
                    }
                    if ((j2 & j4) != 0) {
                        if (dVar != null) {
                            observableField = dVar.f68380k;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            str6 = (String) observableField.e();
                        } else {
                            str6 = null;
                        }
                        if (str6 != null) {
                            zIsEmpty2 = str6.isEmpty();
                        } else {
                            zIsEmpty2 = false;
                        }
                        z3 = !zIsEmpty2;
                    } else {
                        str6 = null;
                        z3 = false;
                    }
                    if ((j2 & j3) != 0) {
                        if (dVar != null) {
                            observableBoolean = dVar.f68377h;
                        } else {
                            observableBoolean = null;
                        }
                        str7 = str6;
                        R(8, observableBoolean);
                        if (observableBoolean != null) {
                            z2 = observableBoolean.b;
                            function0 = function1;
                        }
                        gVar = gVar2;
                        z6 = z8;
                        z5 = z7;
                        z4 = z9;
                        str4 = str5;
                        c0Var = c0VarR3;
                        str = str7;
                    } else {
                        str7 = str6;
                    }
                    function0 = function1;
                    z2 = false;
                    gVar = gVar2;
                    z6 = z8;
                    z5 = z7;
                    z4 = z9;
                    str4 = str5;
                    c0Var = c0VarR3;
                    str = str7;
                } else {
                    j4 = 8832;
                }
                if ((j2 & 8712) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f68375f;
                    } else {
                        observableField3 = null;
                    }
                    j5 = 8704;
                    R(3, observableField3);
                    if (observableField3 != null) {
                        str5 = (String) observableField3.e();
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty4 = str5.isEmpty();
                    } else {
                        zIsEmpty4 = false;
                    }
                    z8 = !zIsEmpty4;
                } else {
                    j5 = 8704;
                    str5 = null;
                    z8 = false;
                }
                if ((j2 & 8768) != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.f68376g;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        zIsEmpty3 = str3.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z9 = !zIsEmpty3;
                } else {
                    str3 = null;
                    z9 = false;
                }
                if ((j2 & j5) != 0) {
                    function1 = null;
                } else {
                    function1 = null;
                }
                if ((j2 & j4) != 0) {
                    if (dVar != null) {
                        observableField = dVar.f68380k;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str6 = (String) observableField.e();
                    } else {
                        str6 = null;
                    }
                    if (str6 != null) {
                        zIsEmpty2 = str6.isEmpty();
                    } else {
                        zIsEmpty2 = false;
                    }
                    z3 = !zIsEmpty2;
                } else {
                    str6 = null;
                    z3 = false;
                }
                if ((j2 & j3) != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.f68377h;
                    } else {
                        observableBoolean = null;
                    }
                    str7 = str6;
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                        function0 = function1;
                    }
                    gVar = gVar2;
                    z6 = z8;
                    z5 = z7;
                    z4 = z9;
                    str4 = str5;
                    c0Var = c0VarR3;
                    str = str7;
                } else {
                    str7 = str6;
                }
                function0 = function1;
                z2 = false;
                gVar = gVar2;
                z6 = z8;
                z5 = z7;
                z4 = z9;
                str4 = str5;
                c0Var = c0VarR3;
                str = str7;
            } else {
                z = true;
                j3 = 8960;
                gVar2 = null;
                str2 = null;
                hVar = null;
            }
            zIsEmpty = false;
            z7 = false;
            if ((j2 & 8708) != 0) {
                j4 = 8832;
                if (dVar != null) {
                    observableInt = dVar.f68373d;
                } else {
                    observableInt = null;
                }
                R(2, observableInt);
                if (observableInt != null) {
                }
                if ((j2 & 8712) != 0) {
                    if (dVar != null) {
                        observableField3 = dVar.f68375f;
                    } else {
                        observableField3 = null;
                    }
                    j5 = 8704;
                    R(3, observableField3);
                    if (observableField3 != null) {
                        str5 = (String) observableField3.e();
                    } else {
                        str5 = null;
                    }
                    if (str5 != null) {
                        zIsEmpty4 = str5.isEmpty();
                    } else {
                        zIsEmpty4 = false;
                    }
                    z8 = !zIsEmpty4;
                } else {
                    j5 = 8704;
                    str5 = null;
                    z8 = false;
                }
                if ((j2 & 8768) != 0) {
                    if (dVar != null) {
                        observableField2 = dVar.f68376g;
                    } else {
                        observableField2 = null;
                    }
                    R(6, observableField2);
                    if (observableField2 != null) {
                        str3 = (String) observableField2.e();
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        zIsEmpty3 = str3.isEmpty();
                    } else {
                        zIsEmpty3 = false;
                    }
                    z9 = !zIsEmpty3;
                } else {
                    str3 = null;
                    z9 = false;
                }
                if ((j2 & j5) != 0) {
                    function1 = null;
                } else {
                    function1 = null;
                }
                if ((j2 & j4) != 0) {
                    if (dVar != null) {
                        observableField = dVar.f68380k;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        str6 = (String) observableField.e();
                    } else {
                        str6 = null;
                    }
                    if (str6 != null) {
                        zIsEmpty2 = str6.isEmpty();
                    } else {
                        zIsEmpty2 = false;
                    }
                    z3 = !zIsEmpty2;
                } else {
                    str6 = null;
                    z3 = false;
                }
                if ((j2 & j3) != 0) {
                    if (dVar != null) {
                        observableBoolean = dVar.f68377h;
                    } else {
                        observableBoolean = null;
                    }
                    str7 = str6;
                    R(8, observableBoolean);
                    if (observableBoolean != null) {
                        z2 = observableBoolean.b;
                        function0 = function1;
                    }
                    gVar = gVar2;
                    z6 = z8;
                    z5 = z7;
                    z4 = z9;
                    str4 = str5;
                    c0Var = c0VarR3;
                    str = str7;
                } else {
                    str7 = str6;
                }
                function0 = function1;
                z2 = false;
                gVar = gVar2;
                z6 = z8;
                z5 = z7;
                z4 = z9;
                str4 = str5;
                c0Var = c0VarR3;
                str = str7;
            } else {
                j4 = 8832;
            }
            if ((j2 & 8712) != 0) {
                if (dVar != null) {
                    observableField3 = dVar.f68375f;
                } else {
                    observableField3 = null;
                }
                j5 = 8704;
                R(3, observableField3);
                if (observableField3 != null) {
                    str5 = (String) observableField3.e();
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    zIsEmpty4 = str5.isEmpty();
                } else {
                    zIsEmpty4 = false;
                }
                z8 = !zIsEmpty4;
            } else {
                j5 = 8704;
                str5 = null;
                z8 = false;
            }
            if ((j2 & 8768) != 0) {
                if (dVar != null) {
                    observableField2 = dVar.f68376g;
                } else {
                    observableField2 = null;
                }
                R(6, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    zIsEmpty3 = str3.isEmpty();
                } else {
                    zIsEmpty3 = false;
                }
                z9 = !zIsEmpty3;
            } else {
                str3 = null;
                z9 = false;
            }
            if ((j2 & j5) != 0) {
                function1 = null;
            } else {
                function1 = null;
            }
            if ((j2 & j4) != 0) {
                if (dVar != null) {
                    observableField = dVar.f68380k;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    str6 = (String) observableField.e();
                } else {
                    str6 = null;
                }
                if (str6 != null) {
                    zIsEmpty2 = str6.isEmpty();
                } else {
                    zIsEmpty2 = false;
                }
                z3 = !zIsEmpty2;
            } else {
                str6 = null;
                z3 = false;
            }
            if ((j2 & j3) != 0) {
                if (dVar != null) {
                    observableBoolean = dVar.f68377h;
                } else {
                    observableBoolean = null;
                }
                str7 = str6;
                R(8, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                    function0 = function1;
                }
                gVar = gVar2;
                z6 = z8;
                z5 = z7;
                z4 = z9;
                str4 = str5;
                c0Var = c0VarR3;
                str = str7;
            } else {
                str7 = str6;
            }
            function0 = function1;
            z2 = false;
            gVar = gVar2;
            z6 = z8;
            z5 = z7;
            z4 = z9;
            str4 = str5;
            c0Var = c0VarR3;
            str = str7;
        } else {
            j2 = j2;
            z = true;
            j3 = 8960;
            j4 = 8832;
            j5 = 8704;
            bool = bool;
            z2 = false;
            zIsEmpty = false;
            z3 = false;
            z4 = false;
            function0 = null;
            i2 = 0;
            str = null;
            str2 = null;
            hVar = null;
            gVar = null;
            str3 = null;
            c0Var = null;
            z5 = false;
            str4 = null;
            z6 = false;
        }
        long j6 = j2 & 10240;
        if (j6 != 0) {
            if (bool == null) {
                z = false;
            }
            if (j6 != 0) {
                j2 = z ? j2 | 131072 : j2 | 65536;
            }
        } else {
            z = false;
        }
        long j7 = j2 & 131072;
        if (j7 != 0) {
            boolean zG = z.G(bool);
            if (j7 != 0) {
                j2 |= zG ? 32768L : 16384L;
            }
            if (zG) {
                i3 = 0;
            } else {
                i3 = 8;
            }
        } else {
            i3 = 0;
        }
        long j8 = j2 & 10240;
        if (j8 != 0) {
            if (!z) {
                i3 = 0;
            }
            i4 = i3;
        } else {
            i4 = 0;
        }
        if ((j2 & 9216) != 0) {
            c.k0(this.w, i5);
        }
        if ((j2 & j5) != 0) {
            c.o0(this.x, function0);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
            b.e(this.x, z3);
        }
        if ((j2 & 8192) != 0) {
            this.x.setButtonSize(NormalButtonSize.Medium);
            this.x.setButtonType(ButtonType.Primary);
        }
        if ((j2 & 8720) != 0) {
            b.e(this.y, zIsEmpty);
            b.e(this.z, z5);
        }
        if ((j2 & 8708) != 0) {
            l.D(this.y, i2);
        }
        if ((j2 & 8754) != 0) {
            AppCompatImageView appCompatImageView = this.z;
            appCompatImageView.getClass();
            if (str2 != null && hVar != null && gVar != null && j.C(Boolean.valueOf(TextUtils.isEmpty(str2)))) {
                gVar.a(hVar.b(appCompatImageView.getLayoutParams().height, appCompatImageView.getLayoutParams().width, str2), appCompatImageView, new f(10));
            }
        }
        if ((j2 & 12288) != 0) {
            m.j0(this.H, i6);
        }
        if (j8 != 0) {
            m.d(this.H, i4);
        }
        if ((j2 & 8768) != 0) {
            b.e(this.A, z4);
            com.bumptech.glide.d.y0(this.A, str3);
        }
        if ((j2 & j3) != 0) {
            b.e(this.B, z2);
        }
        if ((j2 & 8705) != 0) {
            n.J(this.B, c0Var);
        }
        if ((j2 & 8712) != 0) {
            b.e(this.C, z6);
            com.bumptech.glide.d.y0(this.C, str4);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 8192L;
        }
        C();
    }
}
