package in.swiggy.android.foodcommons.databinding;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import com.bumptech.glide.l;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.bindingadapters.r;
import in.swiggy.android.commonsui.bindingadapters.u;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends b {
    public static final SparseIntArray K;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.foodcommons.e.spacer1, 10);
        sparseIntArray.put(in.swiggy.android.foodcommons.e.spacer2, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 12, null, K);
        super(gVar, view, (CardContainer) objArrX[5], (AppCompatImageView) objArrX[6], (AppCompatImageView) objArrX[3], (FrameLayout) objArrX[2], (DLSLottieAnimationView) objArrX[4], (MotionLayout) objArrX[0], (DlsTextView) objArrX[7], (View) objArrX[10], (View) objArrX[11], (DlsTextView) objArrX[9], (DlsTextView) objArrX[8], (CardContainer) objArrX[1]);
        this.J = -1L;
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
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
                    this.J |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.J |= 128;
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
        Z((in.swiggy.android.discovery.contextualtrigger.triggers.e) obj);
        return true;
    }

    @Override // in.swiggy.android.foodcommons.databinding.b
    public final void Z(in.swiggy.android.discovery.contextualtrigger.triggers.e eVar) {
        this.I = eVar;
        synchronized (this) {
            this.J |= 256;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019e  */
    /* JADX WARN: Code duplicated, block: B:57:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x011e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0123  */
    /* JADX WARN: Code duplicated, block: B:63:0x012c  */
    /* JADX WARN: Code duplicated, block: B:64:0x012f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x013a  */
    /* JADX WARN: Code duplicated, block: B:71:0x013f  */
    /* JADX WARN: Code duplicated, block: B:74:0x0148  */
    /* JADX WARN: Code duplicated, block: B:75:0x014f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0159 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x0162  */
    /* JADX WARN: Code duplicated, block: B:84:0x016c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0170  */
    /* JADX WARN: Code duplicated, block: B:88:0x0176  */
    /* JADX WARN: Code duplicated, block: B:91:0x017e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0185  */
    /* JADX WARN: Code duplicated, block: B:96:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0193  */
    /* JADX WARN: Code duplicated, block: B:98:0x0196  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v9, types: [in.swiggy.android.commonsui.glide.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r55v0, types: [androidx.databinding.z, in.swiggy.android.foodcommons.databinding.b, in.swiggy.android.foodcommons.databinding.c] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.String] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        ?? r4;
        in.swiggy.android.dls.cardcontainer.a aVar;
        String str;
        Drawable drawable;
        String str2;
        TextColor textColor;
        String str3;
        String str4;
        TextColor textColor2;
        TextColor textColor3;
        String str5;
        Function0 function0;
        in.swiggy.android.dls.cardcontainer.a aVar2;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        int i6;
        boolean z3;
        int i7;
        int i8;
        Drawable drawable2;
        ?? r5;
        boolean z4;
        int i9;
        int iB;
        TextColor textColor4;
        String str6;
        Drawable drawable3;
        Object obj;
        String str7;
        int i10;
        boolean z5;
        boolean z6;
        int i11;
        long j8;
        Function0 function1;
        Function0 function2;
        boolean z7;
        in.swiggy.android.dls.cardcontainer.a aVar3;
        int i12;
        int i13;
        int i14;
        int i15;
        in.swiggy.android.dls.cardcontainer.a aVar4;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableField observableField3;
        ObservableBoolean observableBoolean;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableField observableField4;
        TextColor textColor5;
        String str8;
        String str9;
        String str10;
        boolean z8;
        boolean z9;
        synchronized (this) {
            j2 = this.J;
            this.J = 0L;
        }
        in.swiggy.android.discovery.contextualtrigger.triggers.e eVar = this.I;
        Object obj2 = null;
        if ((1023 & j2) != 0) {
            if ((j2 & 865) != 0) {
                if (eVar != null) {
                    drawable3 = eVar.f41730d;
                    j4 = 896;
                    observableInt = eVar.f41736j;
                    observableInt2 = eVar.f41737k;
                    j5 = 784;
                    observableField4 = eVar.f41728a;
                } else {
                    j4 = 896;
                    j5 = 784;
                    drawable3 = null;
                    observableInt = null;
                    observableInt2 = null;
                    observableField4 = null;
                }
                R(0, observableInt);
                R(5, observableInt2);
                R(6, observableField4);
                i10 = observableInt != null ? observableInt.b : 0;
                i5 = observableInt2 != null ? observableInt2.b : 0;
                in.swiggy.android.contextualtriggerkit.models.a aVar5 = observableField4 != null ? (in.swiggy.android.contextualtriggerkit.models.a) observableField4.e() : null;
                long j9 = j2 & 832;
                if (j9 != 0) {
                    if (aVar5 != null) {
                        j6 = 776;
                        textColor = aVar5.f39066f;
                        str3 = aVar5.f39063c;
                        j7 = 772;
                        str4 = aVar5.b;
                        textColor2 = aVar5.f39064d;
                        str10 = aVar5.q;
                        z8 = aVar5.f39070j;
                        str9 = aVar5.f39068h;
                        boolean z10 = aVar5.x;
                        str8 = aVar5.f39062a;
                        z9 = z10;
                        textColor5 = aVar5.f39065e;
                    } else {
                        j6 = 776;
                        j7 = 772;
                        textColor5 = null;
                        str8 = null;
                        str9 = null;
                        str10 = null;
                        textColor = null;
                        str3 = null;
                        str4 = null;
                        textColor2 = null;
                        z8 = false;
                        z9 = false;
                    }
                    if (j9 != 0) {
                        j2 |= z9 ? 2048L : FileUtils.ONE_KB;
                    }
                    boolean z11 = !z8;
                    i11 = z9 ? 8 : 0;
                    String str11 = str9;
                    textColor4 = textColor5;
                    String str12 = str10;
                    str6 = str8;
                    j2 = j2;
                    z6 = z8;
                    z5 = z11;
                    str = str11;
                    str7 = str12;
                } else {
                    j6 = 776;
                    j7 = 772;
                    textColor4 = null;
                    str6 = null;
                    str = null;
                    str7 = null;
                    textColor = null;
                    str3 = null;
                    str4 = null;
                    textColor2 = null;
                    z5 = false;
                    z6 = false;
                    i11 = 0;
                }
                obj = aVar5 != null ? aVar5.f39069i : null;
            } else {
                j4 = 896;
                j5 = 784;
                j6 = 776;
                j7 = 772;
                textColor4 = null;
                str6 = null;
                drawable3 = null;
                str = null;
                obj = null;
                str7 = null;
                textColor = null;
                str3 = null;
                str4 = null;
                textColor2 = null;
                i10 = 0;
                i5 = 0;
                z5 = false;
                z6 = false;
                i11 = 0;
            }
            if ((j2 & 770) != 0) {
                j8 = j2;
                ObservableField observableField5 = eVar != null ? eVar.b : null;
                R(1, observableField5);
                if (observableField5 != null) {
                    function1 = (Function0) observableField5.e();
                }
                if ((j8 & j7) != 0) {
                    if (eVar != null) {
                        observableBoolean = eVar.f41735i;
                    } else {
                        observableBoolean = null;
                    }
                    function2 = function1;
                    R(2, observableBoolean);
                    z7 = observableBoolean != null ? observableBoolean.b : false;
                    if ((j8 & j6) != 0) {
                        if (eVar != null) {
                            observableField3 = eVar.f41733g;
                        } else {
                            observableField3 = null;
                        }
                        z3 = z7;
                        R(3, observableField3);
                        if (observableField3 != null) {
                            aVar3 = (in.swiggy.android.dls.cardcontainer.a) observableField3.e();
                        }
                        if ((j8 & 832) != 0 || eVar == null) {
                            i12 = 0;
                            i13 = 0;
                        } else {
                            i13 = eVar.f41732f;
                            i12 = eVar.f41731e;
                        }
                        if ((j8 & j5) != 0) {
                            i14 = i12;
                            if (eVar != null) {
                                observableField2 = eVar.f41734h;
                            } else {
                                observableField2 = null;
                            }
                            i15 = i13;
                            R(4, observableField2);
                            if (observableField2 != null) {
                                aVar4 = (in.swiggy.android.dls.cardcontainer.a) observableField2.e();
                            }
                            if ((j8 & j4) != 0) {
                                if (eVar != null) {
                                    observableField = eVar.f41729c;
                                } else {
                                    observableField = null;
                                }
                                R(7, observableField);
                                if (observableField != null) {
                                    obj2 = (Function0) observableField.e();
                                }
                            }
                            textColor3 = textColor4;
                            i2 = i10;
                            str5 = str7;
                            r4 = obj2;
                            z = z5;
                            function0 = function2;
                            aVar2 = aVar3;
                            i4 = i14;
                            str2 = str6;
                            obj2 = obj;
                            aVar = aVar4;
                            drawable = drawable3;
                            z2 = z6;
                            i3 = i11;
                            j3 = j8;
                            i6 = i15;
                        } else {
                            i14 = i12;
                            i15 = i13;
                        }
                        aVar4 = null;
                        if ((j8 & j4) != 0) {
                            if (eVar != null) {
                                observableField = eVar.f41729c;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                obj2 = (Function0) observableField.e();
                            }
                        }
                        textColor3 = textColor4;
                        i2 = i10;
                        str5 = str7;
                        r4 = obj2;
                        z = z5;
                        function0 = function2;
                        aVar2 = aVar3;
                        i4 = i14;
                        str2 = str6;
                        obj2 = obj;
                        aVar = aVar4;
                        drawable = drawable3;
                        z2 = z6;
                        i3 = i11;
                        j3 = j8;
                        i6 = i15;
                    } else {
                        z3 = z7;
                    }
                    aVar3 = null;
                    if ((j8 & 832) != 0) {
                        i12 = 0;
                        i13 = 0;
                    } else {
                        i12 = 0;
                        i13 = 0;
                    }
                    if ((j8 & j5) != 0) {
                        i14 = i12;
                        if (eVar != null) {
                            observableField2 = eVar.f41734h;
                        } else {
                            observableField2 = null;
                        }
                        i15 = i13;
                        R(4, observableField2);
                        if (observableField2 != null) {
                            aVar4 = (in.swiggy.android.dls.cardcontainer.a) observableField2.e();
                        }
                        if ((j8 & j4) != 0) {
                            if (eVar != null) {
                                observableField = eVar.f41729c;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                obj2 = (Function0) observableField.e();
                            }
                        }
                        textColor3 = textColor4;
                        i2 = i10;
                        str5 = str7;
                        r4 = obj2;
                        z = z5;
                        function0 = function2;
                        aVar2 = aVar3;
                        i4 = i14;
                        str2 = str6;
                        obj2 = obj;
                        aVar = aVar4;
                        drawable = drawable3;
                        z2 = z6;
                        i3 = i11;
                        j3 = j8;
                        i6 = i15;
                    } else {
                        i14 = i12;
                        i15 = i13;
                    }
                    aVar4 = null;
                    if ((j8 & j4) != 0) {
                        if (eVar != null) {
                            observableField = eVar.f41729c;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            obj2 = (Function0) observableField.e();
                        }
                    }
                    textColor3 = textColor4;
                    i2 = i10;
                    str5 = str7;
                    r4 = obj2;
                    z = z5;
                    function0 = function2;
                    aVar2 = aVar3;
                    i4 = i14;
                    str2 = str6;
                    obj2 = obj;
                    aVar = aVar4;
                    drawable = drawable3;
                    z2 = z6;
                    i3 = i11;
                    j3 = j8;
                    i6 = i15;
                } else {
                    function2 = function1;
                }
                if ((j8 & j6) != 0) {
                    if (eVar != null) {
                        observableField3 = eVar.f41733g;
                    } else {
                        observableField3 = null;
                    }
                    z3 = z7;
                    R(3, observableField3);
                    if (observableField3 != null) {
                        aVar3 = (in.swiggy.android.dls.cardcontainer.a) observableField3.e();
                    }
                    if ((j8 & 832) != 0) {
                        i12 = 0;
                        i13 = 0;
                    } else {
                        i12 = 0;
                        i13 = 0;
                    }
                    if ((j8 & j5) != 0) {
                        i14 = i12;
                        if (eVar != null) {
                            observableField2 = eVar.f41734h;
                        } else {
                            observableField2 = null;
                        }
                        i15 = i13;
                        R(4, observableField2);
                        if (observableField2 != null) {
                            aVar4 = (in.swiggy.android.dls.cardcontainer.a) observableField2.e();
                        }
                        if ((j8 & j4) != 0) {
                            if (eVar != null) {
                                observableField = eVar.f41729c;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                obj2 = (Function0) observableField.e();
                            }
                        }
                        textColor3 = textColor4;
                        i2 = i10;
                        str5 = str7;
                        r4 = obj2;
                        z = z5;
                        function0 = function2;
                        aVar2 = aVar3;
                        i4 = i14;
                        str2 = str6;
                        obj2 = obj;
                        aVar = aVar4;
                        drawable = drawable3;
                        z2 = z6;
                        i3 = i11;
                        j3 = j8;
                        i6 = i15;
                    } else {
                        i14 = i12;
                        i15 = i13;
                    }
                    aVar4 = null;
                    if ((j8 & j4) != 0) {
                        if (eVar != null) {
                            observableField = eVar.f41729c;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            obj2 = (Function0) observableField.e();
                        }
                    }
                    textColor3 = textColor4;
                    i2 = i10;
                    str5 = str7;
                    r4 = obj2;
                    z = z5;
                    function0 = function2;
                    aVar2 = aVar3;
                    i4 = i14;
                    str2 = str6;
                    obj2 = obj;
                    aVar = aVar4;
                    drawable = drawable3;
                    z2 = z6;
                    i3 = i11;
                    j3 = j8;
                    i6 = i15;
                } else {
                    z3 = z7;
                }
                aVar3 = null;
                if ((j8 & 832) != 0) {
                    i12 = 0;
                    i13 = 0;
                } else {
                    i12 = 0;
                    i13 = 0;
                }
                if ((j8 & j5) != 0) {
                    i14 = i12;
                    if (eVar != null) {
                        observableField2 = eVar.f41734h;
                    } else {
                        observableField2 = null;
                    }
                    i15 = i13;
                    R(4, observableField2);
                    if (observableField2 != null) {
                        aVar4 = (in.swiggy.android.dls.cardcontainer.a) observableField2.e();
                    }
                    if ((j8 & j4) != 0) {
                        if (eVar != null) {
                            observableField = eVar.f41729c;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            obj2 = (Function0) observableField.e();
                        }
                    }
                    textColor3 = textColor4;
                    i2 = i10;
                    str5 = str7;
                    r4 = obj2;
                    z = z5;
                    function0 = function2;
                    aVar2 = aVar3;
                    i4 = i14;
                    str2 = str6;
                    obj2 = obj;
                    aVar = aVar4;
                    drawable = drawable3;
                    z2 = z6;
                    i3 = i11;
                    j3 = j8;
                    i6 = i15;
                } else {
                    i14 = i12;
                    i15 = i13;
                }
                aVar4 = null;
                if ((j8 & j4) != 0) {
                    if (eVar != null) {
                        observableField = eVar.f41729c;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        obj2 = (Function0) observableField.e();
                    }
                }
                textColor3 = textColor4;
                i2 = i10;
                str5 = str7;
                r4 = obj2;
                z = z5;
                function0 = function2;
                aVar2 = aVar3;
                i4 = i14;
                str2 = str6;
                obj2 = obj;
                aVar = aVar4;
                drawable = drawable3;
                z2 = z6;
                i3 = i11;
                j3 = j8;
                i6 = i15;
            } else {
                j8 = j2;
            }
            function1 = null;
            if ((j8 & j7) != 0) {
                if (eVar != null) {
                    observableBoolean = eVar.f41735i;
                } else {
                    observableBoolean = null;
                }
                function2 = function1;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                }
                if ((j8 & j6) != 0) {
                    if (eVar != null) {
                        observableField3 = eVar.f41733g;
                    } else {
                        observableField3 = null;
                    }
                    z3 = z7;
                    R(3, observableField3);
                    if (observableField3 != null) {
                        aVar3 = (in.swiggy.android.dls.cardcontainer.a) observableField3.e();
                    }
                    if ((j8 & 832) != 0) {
                        i12 = 0;
                        i13 = 0;
                    } else {
                        i12 = 0;
                        i13 = 0;
                    }
                    if ((j8 & j5) != 0) {
                        i14 = i12;
                        if (eVar != null) {
                            observableField2 = eVar.f41734h;
                        } else {
                            observableField2 = null;
                        }
                        i15 = i13;
                        R(4, observableField2);
                        if (observableField2 != null) {
                            aVar4 = (in.swiggy.android.dls.cardcontainer.a) observableField2.e();
                        }
                        if ((j8 & j4) != 0) {
                            if (eVar != null) {
                                observableField = eVar.f41729c;
                            } else {
                                observableField = null;
                            }
                            R(7, observableField);
                            if (observableField != null) {
                                obj2 = (Function0) observableField.e();
                            }
                        }
                        textColor3 = textColor4;
                        i2 = i10;
                        str5 = str7;
                        r4 = obj2;
                        z = z5;
                        function0 = function2;
                        aVar2 = aVar3;
                        i4 = i14;
                        str2 = str6;
                        obj2 = obj;
                        aVar = aVar4;
                        drawable = drawable3;
                        z2 = z6;
                        i3 = i11;
                        j3 = j8;
                        i6 = i15;
                    } else {
                        i14 = i12;
                        i15 = i13;
                    }
                    aVar4 = null;
                    if ((j8 & j4) != 0) {
                        if (eVar != null) {
                            observableField = eVar.f41729c;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            obj2 = (Function0) observableField.e();
                        }
                    }
                    textColor3 = textColor4;
                    i2 = i10;
                    str5 = str7;
                    r4 = obj2;
                    z = z5;
                    function0 = function2;
                    aVar2 = aVar3;
                    i4 = i14;
                    str2 = str6;
                    obj2 = obj;
                    aVar = aVar4;
                    drawable = drawable3;
                    z2 = z6;
                    i3 = i11;
                    j3 = j8;
                    i6 = i15;
                } else {
                    z3 = z7;
                }
                aVar3 = null;
                if ((j8 & 832) != 0) {
                    i12 = 0;
                    i13 = 0;
                } else {
                    i12 = 0;
                    i13 = 0;
                }
                if ((j8 & j5) != 0) {
                    i14 = i12;
                    if (eVar != null) {
                        observableField2 = eVar.f41734h;
                    } else {
                        observableField2 = null;
                    }
                    i15 = i13;
                    R(4, observableField2);
                    if (observableField2 != null) {
                        aVar4 = (in.swiggy.android.dls.cardcontainer.a) observableField2.e();
                    }
                    if ((j8 & j4) != 0) {
                        if (eVar != null) {
                            observableField = eVar.f41729c;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            obj2 = (Function0) observableField.e();
                        }
                    }
                    textColor3 = textColor4;
                    i2 = i10;
                    str5 = str7;
                    r4 = obj2;
                    z = z5;
                    function0 = function2;
                    aVar2 = aVar3;
                    i4 = i14;
                    str2 = str6;
                    obj2 = obj;
                    aVar = aVar4;
                    drawable = drawable3;
                    z2 = z6;
                    i3 = i11;
                    j3 = j8;
                    i6 = i15;
                } else {
                    i14 = i12;
                    i15 = i13;
                }
                aVar4 = null;
                if ((j8 & j4) != 0) {
                    if (eVar != null) {
                        observableField = eVar.f41729c;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        obj2 = (Function0) observableField.e();
                    }
                }
                textColor3 = textColor4;
                i2 = i10;
                str5 = str7;
                r4 = obj2;
                z = z5;
                function0 = function2;
                aVar2 = aVar3;
                i4 = i14;
                str2 = str6;
                obj2 = obj;
                aVar = aVar4;
                drawable = drawable3;
                z2 = z6;
                i3 = i11;
                j3 = j8;
                i6 = i15;
            } else {
                function2 = function1;
            }
            if ((j8 & j6) != 0) {
                if (eVar != null) {
                    observableField3 = eVar.f41733g;
                } else {
                    observableField3 = null;
                }
                z3 = z7;
                R(3, observableField3);
                if (observableField3 != null) {
                    aVar3 = (in.swiggy.android.dls.cardcontainer.a) observableField3.e();
                }
                if ((j8 & 832) != 0) {
                    i12 = 0;
                    i13 = 0;
                } else {
                    i12 = 0;
                    i13 = 0;
                }
                if ((j8 & j5) != 0) {
                    i14 = i12;
                    if (eVar != null) {
                        observableField2 = eVar.f41734h;
                    } else {
                        observableField2 = null;
                    }
                    i15 = i13;
                    R(4, observableField2);
                    if (observableField2 != null) {
                        aVar4 = (in.swiggy.android.dls.cardcontainer.a) observableField2.e();
                    }
                    if ((j8 & j4) != 0) {
                        if (eVar != null) {
                            observableField = eVar.f41729c;
                        } else {
                            observableField = null;
                        }
                        R(7, observableField);
                        if (observableField != null) {
                            obj2 = (Function0) observableField.e();
                        }
                    }
                    textColor3 = textColor4;
                    i2 = i10;
                    str5 = str7;
                    r4 = obj2;
                    z = z5;
                    function0 = function2;
                    aVar2 = aVar3;
                    i4 = i14;
                    str2 = str6;
                    obj2 = obj;
                    aVar = aVar4;
                    drawable = drawable3;
                    z2 = z6;
                    i3 = i11;
                    j3 = j8;
                    i6 = i15;
                } else {
                    i14 = i12;
                    i15 = i13;
                }
                aVar4 = null;
                if ((j8 & j4) != 0) {
                    if (eVar != null) {
                        observableField = eVar.f41729c;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        obj2 = (Function0) observableField.e();
                    }
                }
                textColor3 = textColor4;
                i2 = i10;
                str5 = str7;
                r4 = obj2;
                z = z5;
                function0 = function2;
                aVar2 = aVar3;
                i4 = i14;
                str2 = str6;
                obj2 = obj;
                aVar = aVar4;
                drawable = drawable3;
                z2 = z6;
                i3 = i11;
                j3 = j8;
                i6 = i15;
            } else {
                z3 = z7;
            }
            aVar3 = null;
            if ((j8 & 832) != 0) {
                i12 = 0;
                i13 = 0;
            } else {
                i12 = 0;
                i13 = 0;
            }
            if ((j8 & j5) != 0) {
                i14 = i12;
                if (eVar != null) {
                    observableField2 = eVar.f41734h;
                } else {
                    observableField2 = null;
                }
                i15 = i13;
                R(4, observableField2);
                if (observableField2 != null) {
                    aVar4 = (in.swiggy.android.dls.cardcontainer.a) observableField2.e();
                }
                if ((j8 & j4) != 0) {
                    if (eVar != null) {
                        observableField = eVar.f41729c;
                    } else {
                        observableField = null;
                    }
                    R(7, observableField);
                    if (observableField != null) {
                        obj2 = (Function0) observableField.e();
                    }
                }
                textColor3 = textColor4;
                i2 = i10;
                str5 = str7;
                r4 = obj2;
                z = z5;
                function0 = function2;
                aVar2 = aVar3;
                i4 = i14;
                str2 = str6;
                obj2 = obj;
                aVar = aVar4;
                drawable = drawable3;
                z2 = z6;
                i3 = i11;
                j3 = j8;
                i6 = i15;
            } else {
                i14 = i12;
                i15 = i13;
            }
            aVar4 = null;
            if ((j8 & j4) != 0) {
                if (eVar != null) {
                    observableField = eVar.f41729c;
                } else {
                    observableField = null;
                }
                R(7, observableField);
                if (observableField != null) {
                    obj2 = (Function0) observableField.e();
                }
            }
            textColor3 = textColor4;
            i2 = i10;
            str5 = str7;
            r4 = obj2;
            z = z5;
            function0 = function2;
            aVar2 = aVar3;
            i4 = i14;
            str2 = str6;
            obj2 = obj;
            aVar = aVar4;
            drawable = drawable3;
            z2 = z6;
            i3 = i11;
            j3 = j8;
            i6 = i15;
        } else {
            j3 = j2;
            j4 = 896;
            j5 = 784;
            j6 = 776;
            j7 = 772;
            r4 = 0;
            aVar = null;
            str = null;
            drawable = null;
            str2 = null;
            textColor = null;
            str3 = null;
            str4 = null;
            textColor2 = null;
            textColor3 = null;
            str5 = null;
            function0 = null;
            aVar2 = null;
            i2 = 0;
            i3 = 0;
            z = false;
            z2 = false;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            z3 = false;
        }
        if ((j3 & j4) != 0) {
            com.facebook.appevents.c.o0(this.w, r4);
            com.facebook.appevents.c.o0(this.x, r4);
        }
        if ((j3 & j5) != 0) {
            this.w.setDataModel(aVar);
        }
        if ((j3 & 832) != 0) {
            m.d(this.w, i3);
            AppCompatImageView appCompatImageView = this.x;
            appCompatImageView.getClass();
            if (str != null) {
                appCompatImageView.setImageTintList(ColorStateList.valueOf(com.facebook.appevents.internal.e.Q(str, 0)));
                appCompatImageView.setColorFilter(com.facebook.appevents.internal.e.Q(str, 0));
            }
            com.facebook.appevents.c.z0(this.y, z);
            com.facebook.appevents.c.z0(this.A, z2);
            int i16 = i5;
            drawable2 = drawable;
            i8 = i16;
            ?? r6 = obj2;
            z4 = z3;
            i7 = i2;
            u.v(this.A, r6, i6, i4, drawable2, "ContextualTrigger", null, null, null, null, null, null);
            com.bumptech.glide.d.y0(this.C, str2);
            u.n(this.C, textColor);
            u.n(this.F, textColor2);
            com.bumptech.glide.d.y0(this.F, str3);
            com.bumptech.glide.d.y0(this.G, str4);
            u.n(this.G, textColor3);
            r5 = r6;
            if (z.p >= 4) {
                this.H.setContentDescription(str5);
                r5 = r6;
            }
        } else {
            i7 = i2;
            i8 = i5;
            drawable2 = drawable;
            r5 = obj2;
            z4 = z3;
        }
        if ((j3 & 865) != 0) {
            AppCompatImageView appCompatImageView2 = this.y;
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = BucketKey$BucketKeyValue.AGGRESSIVE;
            appCompatImageView2.getClass();
            try {
                Resources resources = appCompatImageView2.getContext().getResources();
                int iB2 = Integer.MIN_VALUE;
                int i17 = i7;
                if (i17 == Integer.MIN_VALUE) {
                    iB = Integer.MIN_VALUE;
                    i9 = 1;
                } else {
                    i9 = 1;
                    iB = kotlin.math.c.b(TypedValue.applyDimension(1, i17, resources.getDisplayMetrics()));
                }
                int i18 = i8;
                if (i18 != Integer.MIN_VALUE) {
                    iB2 = kotlin.math.c.b(TypedValue.applyDimension(i9, i18, resources.getDisplayMetrics()));
                }
                if (!TextUtils.isEmpty(r5)) {
                    ?? r3 = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(appCompatImageView2.getContext());
                    r3.getClass();
                    l lVarT = r3.t(r5);
                    bucketKey$BucketKeyValue.getClass();
                    l lVar = (l) lVarT.C(new com.bumptech.glide.load.engine.d(bucketKey$BucketKeyValue));
                    Context context = appCompatImageView2.getContext();
                    context.getClass();
                    lVar.R(new r(context, 0, r5)).a(((com.bumptech.glide.request.g) new in.swiggy.android.commonsui.glide.b().w(drawable2)).u(iB, iB2)).P(appCompatImageView2);
                }
            } catch (Throwable th) {
                w.l("l", th);
            }
        }
        if ((j3 & 770) != 0) {
            Function0 function3 = function0;
            com.facebook.appevents.c.o0(this.z, function3);
            com.facebook.appevents.c.o0(this.H, function3);
        }
        if ((j3 & j7) != 0) {
            this.A.setIsInForeground(z4);
        }
        if ((j3 & j6) != 0) {
            this.H.setDataModel(aVar2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.J != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.J = 512L;
        }
        C();
    }
}
