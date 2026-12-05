package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.material.imageview.ShapeableImageView;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.view.SwiggyImageView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class t4 extends androidx.databinding.z {
    public final DlsTextView A;
    public final MaterialTextView B;
    public final ShapeableImageView C;
    public final DLSLottieAnimationView D;
    public in.swiggy.android.mvvm.viewmodels.dynamicWidget.a E;
    public u1 F;
    public u1 G;
    public u1 H;
    public long I;
    public final SwiggyImageView w;
    public final FrameLayout x;
    public final FrameLayout y;
    public final FrameLayout z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(androidx.databinding.g gVar, View view) {
        super(13, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 9, null, null);
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[1];
        FrameLayout frameLayout = (FrameLayout) objArrX[8];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[7];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        MaterialTextView materialTextView = (MaterialTextView) objArrX[6];
        ShapeableImageView shapeableImageView = (ShapeableImageView) objArrX[4];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[2];
        this.w = swiggyImageView;
        this.x = frameLayout;
        this.y = frameLayout2;
        this.z = frameLayout3;
        this.A = dlsTextView;
        this.B = materialTextView;
        this.C = shapeableImageView;
        this.D = dLSLottieAnimationView;
        this.I = -1L;
        swiggyImageView.setTag(null);
        frameLayout.setTag(null);
        frameLayout2.setTag(null);
        frameLayout3.setTag(null);
        dlsTextView.setTag(null);
        materialTextView.setTag(null);
        shapeableImageView.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        dLSLottieAnimationView.setTag(null);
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
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4096;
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
        this.E = (in.swiggy.android.mvvm.viewmodels.dynamicWidget.a) obj;
        synchronized (this) {
            this.I |= 8192;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012a  */
    /* JADX WARN: Code duplicated, block: B:103:0x013a  */
    /* JADX WARN: Code duplicated, block: B:104:0x013d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0140  */
    /* JADX WARN: Code duplicated, block: B:107:0x0147  */
    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0157 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x018e  */
    /* JADX WARN: Code duplicated, block: B:127:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x019e  */
    /* JADX WARN: Code duplicated, block: B:130:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:140:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:146:0x01da  */
    /* JADX WARN: Code duplicated, block: B:149:0x01e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:154:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:158:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0201  */
    /* JADX WARN: Code duplicated, block: B:160:0x0204  */
    /* JADX WARN: Code duplicated, block: B:163:0x020d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0228  */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:41:0x0081 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:90:0x010d  */
    /* JADX WARN: Code duplicated, block: B:93:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0117  */
    /* JADX WARN: Code duplicated, block: B:96:0x011b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0124  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r13v10, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v51, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [androidx.databinding.ObservableFloat, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r49v0 */
    /* JADX WARN: Type inference failed for: r49v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r49v4 */
    /* JADX WARN: Type inference failed for: r49v5 */
    /* JADX WARN: Type inference failed for: r52v0 */
    /* JADX WARN: Type inference failed for: r52v1, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r52v2 */
    /* JADX WARN: Type inference failed for: r52v3 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r61v0, types: [androidx.databinding.z, in.swiggy.android.commonapp.databinding.t4] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r7v10, types: [in.swiggy.android.widget.multisizemxn.item.d] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [in.swiggy.android.dls.textview.TextColor] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r9v10, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    @Override // androidx.databinding.z
    public final void g() throws Throwable {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        float f2;
        ?? r5;
        ?? r6;
        ?? r7;
        ?? r8;
        ?? r9;
        Object obj;
        ?? r13;
        Object obj2;
        ?? r49;
        ?? r52;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        long j8;
        float f3;
        float f4;
        float f5;
        Throwable th;
        float f6;
        Object obj3;
        Object obj4;
        long j9;
        int i8;
        long j10;
        Object obj5;
        int i9;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        int iF;
        int i10;
        Object obj11;
        ?? r0;
        ?? r2;
        ?? r3;
        ?? r4;
        ?? r10;
        u1 u1Var;
        u1 u1Var2;
        ?? r14;
        Object obj12;
        ?? r11;
        Drawable drawable;
        ?? r15;
        ?? r12;
        ?? r16;
        boolean z;
        long j11;
        ?? U3;
        ?? r17;
        ?? r18;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVar = this.E;
        long j12 = 32767 & j2;
        float f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j12 != 0) {
            if ((j2 & 24577) == 0) {
                f5 = 0.0f;
            } else {
                ObservableFloat observableFloat = aVar != null ? aVar.E : null;
                R(0, observableFloat);
                if (observableFloat != null) {
                    f5 = observableFloat.b;
                } else {
                    f5 = 0.0f;
                }
            }
            if ((j2 & 24578) != 0) {
                ObservableFloat observableFloat2 = aVar != null ? aVar.F : null;
                th = null;
                R(1, observableFloat2);
                if (observableFloat2 != null) {
                    f6 = observableFloat2.b;
                }
                if ((j2 & 24580) != 0) {
                    if (aVar != null) {
                        r18 = aVar.z;
                    } else {
                        r18 = th;
                    }
                    j3 = 26624;
                    R(2, r18);
                    if (r18 != 0) {
                        obj3 = (String) r18.e();
                    }
                    if ((j2 & 28672) == 0) {
                        obj4 = th;
                    } else {
                        if (aVar != null) {
                            U3 = aVar.U3();
                        } else {
                            U3 = th;
                        }
                        if (U3 != 0) {
                            r17 = U3.f75923i;
                        } else {
                            r17 = th;
                        }
                        R(12, r17);
                        if (r17 != 0) {
                            obj4 = (Map) r17.e();
                        } else {
                            obj4 = th;
                        }
                    }
                    j9 = j2 & 24584;
                    j4 = 25600;
                    j5 = 25088;
                    if (j9 != 0) {
                        if (aVar != null) {
                            r16 = aVar.f58097f;
                        } else {
                            r16 = th;
                        }
                        R(3, r16);
                        if (r16 != 0) {
                            z = r16.b;
                        } else {
                            z = false;
                        }
                        if (j9 != 0) {
                            if (z) {
                                j11 = 327680;
                            } else {
                                j11 = 163840;
                            }
                            j2 |= j11;
                        }
                        if (z) {
                            i8 = 8;
                        } else {
                            i8 = 0;
                        }
                        if (z) {
                            i4 = 8;
                        }
                        j6 = 24832;
                        if ((j2 & 24592) == 0) {
                            i5 = 0;
                        } else {
                            if (aVar != null) {
                                r12 = aVar.C;
                            } else {
                                r12 = th;
                            }
                            R(4, r12);
                            if (r12 != 0) {
                                i5 = r12.b;
                            } else {
                                i5 = 0;
                            }
                        }
                        j7 = 24576;
                        if ((j2 & 24608) == 0) {
                            obj2 = th;
                        } else {
                            if (aVar != null) {
                                r15 = aVar.y;
                            } else {
                                r15 = th;
                            }
                            R(5, r15);
                            if (r15 != 0) {
                                obj2 = (String) r15.e();
                            } else {
                                obj2 = th;
                            }
                        }
                        if ((j2 & 24768) != 0) {
                            if (aVar != null) {
                                drawable = aVar.t;
                                if (drawable != null) {
                                    Intrinsics.l("placeHolderImageRes");
                                    throw th;
                                }
                                ObservableInt observableInt = aVar.f58098g;
                                ObservableField observableField = aVar.f58095d;
                                i9 = aVar.f58099h;
                                r11 = observableField;
                                obj12 = drawable;
                                r14 = observableInt;
                            } else {
                                Throwable th2 = th;
                                Throwable th3 = th2;
                                r14 = th3;
                                i9 = 0;
                                r11 = th2;
                                obj12 = th3;
                            }
                            j10 = j2;
                            R(6, r14);
                            R(7, r11);
                            if (r14 != 0) {
                                i6 = r14.b;
                            } else {
                                i6 = 0;
                            }
                            if (r11 != 0) {
                                obj6 = (String) r11.e();
                                obj5 = obj12;
                            } else {
                                obj6 = th;
                                obj5 = obj12;
                            }
                        } else {
                            j10 = j2;
                            Throwable th4 = th;
                            obj5 = th4;
                            i6 = 0;
                            i9 = 0;
                            obj6 = th4;
                        }
                        if ((j10 & 24576) != 0 || aVar == null) {
                            i6 = i6;
                            obj7 = obj6;
                            Throwable th5 = th;
                            Throwable th6 = th5;
                            obj8 = th6;
                            obj10 = th5;
                            obj9 = th6;
                        } else {
                            u1 u1Var3 = this.F;
                            u1 u1Var4 = u1Var3;
                            if (u1Var3 == null) {
                                u1 u1Var5 = new u1(5);
                                this.F = u1Var5;
                                u1Var4 = u1Var5;
                            }
                            u1Var4.b = aVar;
                            u1 u1Var6 = this.G;
                            if (u1Var6 == null) {
                                u1 u1Var7 = new u1(3);
                                this.G = u1Var7;
                                u1Var = u1Var7;
                            } else {
                                u1Var = u1Var6;
                            }
                            u1Var.b = aVar;
                            u1 u1Var8 = this.H;
                            if (u1Var8 == null) {
                                u1 u1Var9 = new u1(4);
                                this.H = u1Var9;
                                u1Var2 = u1Var9;
                            } else {
                                u1Var2 = u1Var8;
                            }
                            u1Var2.b = aVar;
                            obj10 = u1Var2;
                            obj9 = u1Var4;
                            obj8 = u1Var;
                            obj7 = obj6;
                        }
                        if ((j10 & 24832) != 0) {
                            if (aVar != null) {
                                r4 = aVar.A;
                            } else {
                                r4 = th;
                            }
                            R(8, r4);
                            if (r4 != 0) {
                                r10 = (Integer) r4.e();
                            } else {
                                r10 = th;
                            }
                            iF = androidx.databinding.z.F(r10);
                        } else {
                            iF = 0;
                        }
                        if ((j10 & 25088) != 0) {
                            if (aVar != null) {
                                r3 = aVar.D;
                            } else {
                                r3 = th;
                            }
                            i10 = iF;
                            R(9, r3);
                            if (r3 != 0) {
                                f7 = r3.b;
                            }
                        } else {
                            i10 = iF;
                        }
                        if ((j10 & 25600) == 0) {
                            obj11 = th;
                        } else {
                            if (aVar != null) {
                                r2 = aVar.B;
                            } else {
                                r2 = th;
                            }
                            R(10, r2);
                            if (r2 != 0) {
                                obj11 = (TextColor) r2.e();
                            } else {
                                obj11 = th;
                            }
                        }
                        if ((j10 & j3) == 0) {
                            f4 = f6;
                            i3 = i8;
                            i2 = i10;
                            r8 = obj11;
                            f3 = f5;
                            r6 = obj10;
                            Object obj13 = obj4;
                            r7 = obj3;
                            r5 = th;
                            j8 = j10;
                            r52 = obj5;
                            i7 = i9;
                            f2 = f7;
                            obj = obj13;
                            r9 = obj9;
                            r13 = obj8;
                            r49 = obj7;
                        } else {
                            if (aVar != null) {
                                r0 = aVar.H;
                            } else {
                                r0 = th;
                            }
                            R(11, r0);
                            if (r0 != 0) {
                                Object obj14 = obj3;
                                r5 = (String) r0.e();
                                i2 = i10;
                                j8 = j10;
                                r52 = obj5;
                                obj = obj4;
                                r7 = obj14;
                                f4 = f6;
                                i3 = i8;
                                i7 = i9;
                                f2 = f7;
                                r8 = obj11;
                                f3 = f5;
                                r6 = obj10;
                                r9 = obj9;
                                r13 = obj8;
                                r49 = obj7;
                            } else {
                                f4 = f6;
                                i3 = i8;
                                i2 = i10;
                                r8 = obj11;
                                f3 = f5;
                                r6 = obj10;
                                Object obj15 = obj4;
                                r7 = obj3;
                                r5 = th;
                                j8 = j10;
                                r52 = obj5;
                                i7 = i9;
                                f2 = f7;
                                obj = obj15;
                                r9 = obj9;
                                r13 = obj8;
                                r49 = obj7;
                            }
                        }
                    } else {
                        i8 = 0;
                    }
                    i4 = 0;
                    j6 = 24832;
                    if ((j2 & 24592) == 0) {
                        i5 = 0;
                    } else {
                        if (aVar != null) {
                            r12 = aVar.C;
                        } else {
                            r12 = th;
                        }
                        R(4, r12);
                        if (r12 != 0) {
                            i5 = r12.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    j7 = 24576;
                    if ((j2 & 24608) == 0) {
                        obj2 = th;
                    } else {
                        if (aVar != null) {
                            r15 = aVar.y;
                        } else {
                            r15 = th;
                        }
                        R(5, r15);
                        if (r15 != 0) {
                            obj2 = (String) r15.e();
                        } else {
                            obj2 = th;
                        }
                    }
                    if ((j2 & 24768) != 0) {
                        if (aVar != null) {
                            drawable = aVar.t;
                            if (drawable != null) {
                                Intrinsics.l("placeHolderImageRes");
                                throw th;
                            }
                            ObservableInt observableInt2 = aVar.f58098g;
                            ObservableField observableField2 = aVar.f58095d;
                            i9 = aVar.f58099h;
                            r11 = observableField2;
                            obj12 = drawable;
                            r14 = observableInt2;
                        } else {
                            Throwable th7 = th;
                            Throwable th8 = th7;
                            r14 = th8;
                            i9 = 0;
                            r11 = th7;
                            obj12 = th8;
                        }
                        j10 = j2;
                        R(6, r14);
                        R(7, r11);
                        if (r14 != 0) {
                            i6 = r14.b;
                        } else {
                            i6 = 0;
                        }
                        if (r11 != 0) {
                            obj6 = (String) r11.e();
                            obj5 = obj12;
                        } else {
                            obj6 = th;
                            obj5 = obj12;
                        }
                    } else {
                        j10 = j2;
                        Throwable th9 = th;
                        obj5 = th9;
                        i6 = 0;
                        i9 = 0;
                        obj6 = th9;
                    }
                    if ((j10 & 24576) != 0) {
                        i6 = i6;
                        obj7 = obj6;
                        Throwable th10 = th;
                        Throwable th11 = th10;
                        obj8 = th11;
                        obj10 = th10;
                        obj9 = th11;
                    } else {
                        i6 = i6;
                        obj7 = obj6;
                        Throwable th12 = th;
                        Throwable th13 = th12;
                        obj8 = th13;
                        obj10 = th12;
                        obj9 = th13;
                    }
                    if ((j10 & 24832) != 0) {
                        if (aVar != null) {
                            r4 = aVar.A;
                        } else {
                            r4 = th;
                        }
                        R(8, r4);
                        if (r4 != 0) {
                            r10 = (Integer) r4.e();
                        } else {
                            r10 = th;
                        }
                        iF = androidx.databinding.z.F(r10);
                    } else {
                        iF = 0;
                    }
                    if ((j10 & 25088) != 0) {
                        if (aVar != null) {
                            r3 = aVar.D;
                        } else {
                            r3 = th;
                        }
                        i10 = iF;
                        R(9, r3);
                        if (r3 != 0) {
                            f7 = r3.b;
                        }
                    } else {
                        i10 = iF;
                    }
                    if ((j10 & 25600) == 0) {
                        obj11 = th;
                    } else {
                        if (aVar != null) {
                            r2 = aVar.B;
                        } else {
                            r2 = th;
                        }
                        R(10, r2);
                        if (r2 != 0) {
                            obj11 = (TextColor) r2.e();
                        } else {
                            obj11 = th;
                        }
                    }
                    if ((j10 & j3) == 0) {
                        f4 = f6;
                        i3 = i8;
                        i2 = i10;
                        r8 = obj11;
                        f3 = f5;
                        r6 = obj10;
                        Object obj16 = obj4;
                        r7 = obj3;
                        r5 = th;
                        j8 = j10;
                        r52 = obj5;
                        i7 = i9;
                        f2 = f7;
                        obj = obj16;
                        r9 = obj9;
                        r13 = obj8;
                        r49 = obj7;
                    } else {
                        if (aVar != null) {
                            r0 = aVar.H;
                        } else {
                            r0 = th;
                        }
                        R(11, r0);
                        if (r0 != 0) {
                            Object obj17 = obj3;
                            r5 = (String) r0.e();
                            i2 = i10;
                            j8 = j10;
                            r52 = obj5;
                            obj = obj4;
                            r7 = obj17;
                            f4 = f6;
                            i3 = i8;
                            i7 = i9;
                            f2 = f7;
                            r8 = obj11;
                            f3 = f5;
                            r6 = obj10;
                            r9 = obj9;
                            r13 = obj8;
                            r49 = obj7;
                        } else {
                            f4 = f6;
                            i3 = i8;
                            i2 = i10;
                            r8 = obj11;
                            f3 = f5;
                            r6 = obj10;
                            Object obj18 = obj4;
                            r7 = obj3;
                            r5 = th;
                            j8 = j10;
                            r52 = obj5;
                            i7 = i9;
                            f2 = f7;
                            obj = obj18;
                            r9 = obj9;
                            r13 = obj8;
                            r49 = obj7;
                        }
                    }
                } else {
                    j3 = 26624;
                }
                obj3 = th;
                if ((j2 & 28672) == 0) {
                    obj4 = th;
                } else {
                    if (aVar != null) {
                        U3 = aVar.U3();
                    } else {
                        U3 = th;
                    }
                    if (U3 != 0) {
                        r17 = U3.f75923i;
                    } else {
                        r17 = th;
                    }
                    R(12, r17);
                    if (r17 != 0) {
                        obj4 = (Map) r17.e();
                    } else {
                        obj4 = th;
                    }
                }
                j9 = j2 & 24584;
                j4 = 25600;
                j5 = 25088;
                if (j9 != 0) {
                    if (aVar != null) {
                        r16 = aVar.f58097f;
                    } else {
                        r16 = th;
                    }
                    R(3, r16);
                    if (r16 != 0) {
                        z = r16.b;
                    } else {
                        z = false;
                    }
                    if (j9 != 0) {
                        if (z) {
                            j11 = 327680;
                        } else {
                            j11 = 163840;
                        }
                        j2 |= j11;
                    }
                    if (z) {
                        i8 = 8;
                    } else {
                        i8 = 0;
                    }
                    if (z) {
                        i4 = 8;
                    }
                    j6 = 24832;
                    if ((j2 & 24592) == 0) {
                        i5 = 0;
                    } else {
                        if (aVar != null) {
                            r12 = aVar.C;
                        } else {
                            r12 = th;
                        }
                        R(4, r12);
                        if (r12 != 0) {
                            i5 = r12.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    j7 = 24576;
                    if ((j2 & 24608) == 0) {
                        obj2 = th;
                    } else {
                        if (aVar != null) {
                            r15 = aVar.y;
                        } else {
                            r15 = th;
                        }
                        R(5, r15);
                        if (r15 != 0) {
                            obj2 = (String) r15.e();
                        } else {
                            obj2 = th;
                        }
                    }
                    if ((j2 & 24768) != 0) {
                        if (aVar != null) {
                            drawable = aVar.t;
                            if (drawable != null) {
                                Intrinsics.l("placeHolderImageRes");
                                throw th;
                            }
                            ObservableInt observableInt3 = aVar.f58098g;
                            ObservableField observableField3 = aVar.f58095d;
                            i9 = aVar.f58099h;
                            r11 = observableField3;
                            obj12 = drawable;
                            r14 = observableInt3;
                        } else {
                            Throwable th14 = th;
                            Throwable th15 = th14;
                            r14 = th15;
                            i9 = 0;
                            r11 = th14;
                            obj12 = th15;
                        }
                        j10 = j2;
                        R(6, r14);
                        R(7, r11);
                        if (r14 != 0) {
                            i6 = r14.b;
                        } else {
                            i6 = 0;
                        }
                        if (r11 != 0) {
                            obj6 = (String) r11.e();
                            obj5 = obj12;
                        } else {
                            obj6 = th;
                            obj5 = obj12;
                        }
                    } else {
                        j10 = j2;
                        Throwable th16 = th;
                        obj5 = th16;
                        i6 = 0;
                        i9 = 0;
                        obj6 = th16;
                    }
                    if ((j10 & 24576) != 0) {
                        i6 = i6;
                        obj7 = obj6;
                        Throwable th17 = th;
                        Throwable th18 = th17;
                        obj8 = th18;
                        obj10 = th17;
                        obj9 = th18;
                    } else {
                        i6 = i6;
                        obj7 = obj6;
                        Throwable th19 = th;
                        Throwable th110 = th19;
                        obj8 = th110;
                        obj10 = th19;
                        obj9 = th110;
                    }
                    if ((j10 & 24832) != 0) {
                        if (aVar != null) {
                            r4 = aVar.A;
                        } else {
                            r4 = th;
                        }
                        R(8, r4);
                        if (r4 != 0) {
                            r10 = (Integer) r4.e();
                        } else {
                            r10 = th;
                        }
                        iF = androidx.databinding.z.F(r10);
                    } else {
                        iF = 0;
                    }
                    if ((j10 & 25088) != 0) {
                        if (aVar != null) {
                            r3 = aVar.D;
                        } else {
                            r3 = th;
                        }
                        i10 = iF;
                        R(9, r3);
                        if (r3 != 0) {
                            f7 = r3.b;
                        }
                    } else {
                        i10 = iF;
                    }
                    if ((j10 & 25600) == 0) {
                        obj11 = th;
                    } else {
                        if (aVar != null) {
                            r2 = aVar.B;
                        } else {
                            r2 = th;
                        }
                        R(10, r2);
                        if (r2 != 0) {
                            obj11 = (TextColor) r2.e();
                        } else {
                            obj11 = th;
                        }
                    }
                    if ((j10 & j3) == 0) {
                        f4 = f6;
                        i3 = i8;
                        i2 = i10;
                        r8 = obj11;
                        f3 = f5;
                        r6 = obj10;
                        Object obj19 = obj4;
                        r7 = obj3;
                        r5 = th;
                        j8 = j10;
                        r52 = obj5;
                        i7 = i9;
                        f2 = f7;
                        obj = obj19;
                        r9 = obj9;
                        r13 = obj8;
                        r49 = obj7;
                    } else {
                        if (aVar != null) {
                            r0 = aVar.H;
                        } else {
                            r0 = th;
                        }
                        R(11, r0);
                        if (r0 != 0) {
                            Object obj110 = obj3;
                            r5 = (String) r0.e();
                            i2 = i10;
                            j8 = j10;
                            r52 = obj5;
                            obj = obj4;
                            r7 = obj110;
                            f4 = f6;
                            i3 = i8;
                            i7 = i9;
                            f2 = f7;
                            r8 = obj11;
                            f3 = f5;
                            r6 = obj10;
                            r9 = obj9;
                            r13 = obj8;
                            r49 = obj7;
                        } else {
                            f4 = f6;
                            i3 = i8;
                            i2 = i10;
                            r8 = obj11;
                            f3 = f5;
                            r6 = obj10;
                            Object obj111 = obj4;
                            r7 = obj3;
                            r5 = th;
                            j8 = j10;
                            r52 = obj5;
                            i7 = i9;
                            f2 = f7;
                            obj = obj111;
                            r9 = obj9;
                            r13 = obj8;
                            r49 = obj7;
                        }
                    }
                } else {
                    i8 = 0;
                }
                i4 = 0;
                j6 = 24832;
                if ((j2 & 24592) == 0) {
                    i5 = 0;
                } else {
                    if (aVar != null) {
                        r12 = aVar.C;
                    } else {
                        r12 = th;
                    }
                    R(4, r12);
                    if (r12 != 0) {
                        i5 = r12.b;
                    } else {
                        i5 = 0;
                    }
                }
                j7 = 24576;
                if ((j2 & 24608) == 0) {
                    obj2 = th;
                } else {
                    if (aVar != null) {
                        r15 = aVar.y;
                    } else {
                        r15 = th;
                    }
                    R(5, r15);
                    if (r15 != 0) {
                        obj2 = (String) r15.e();
                    } else {
                        obj2 = th;
                    }
                }
                if ((j2 & 24768) != 0) {
                    if (aVar != null) {
                        drawable = aVar.t;
                        if (drawable != null) {
                            Intrinsics.l("placeHolderImageRes");
                            throw th;
                        }
                        ObservableInt observableInt4 = aVar.f58098g;
                        ObservableField observableField4 = aVar.f58095d;
                        i9 = aVar.f58099h;
                        r11 = observableField4;
                        obj12 = drawable;
                        r14 = observableInt4;
                    } else {
                        Throwable th111 = th;
                        Throwable th112 = th111;
                        r14 = th112;
                        i9 = 0;
                        r11 = th111;
                        obj12 = th112;
                    }
                    j10 = j2;
                    R(6, r14);
                    R(7, r11);
                    if (r14 != 0) {
                        i6 = r14.b;
                    } else {
                        i6 = 0;
                    }
                    if (r11 != 0) {
                        obj6 = (String) r11.e();
                        obj5 = obj12;
                    } else {
                        obj6 = th;
                        obj5 = obj12;
                    }
                } else {
                    j10 = j2;
                    Throwable th113 = th;
                    obj5 = th113;
                    i6 = 0;
                    i9 = 0;
                    obj6 = th113;
                }
                if ((j10 & 24576) != 0) {
                    i6 = i6;
                    obj7 = obj6;
                    Throwable th114 = th;
                    Throwable th115 = th114;
                    obj8 = th115;
                    obj10 = th114;
                    obj9 = th115;
                } else {
                    i6 = i6;
                    obj7 = obj6;
                    Throwable th116 = th;
                    Throwable th117 = th116;
                    obj8 = th117;
                    obj10 = th116;
                    obj9 = th117;
                }
                if ((j10 & 24832) != 0) {
                    if (aVar != null) {
                        r4 = aVar.A;
                    } else {
                        r4 = th;
                    }
                    R(8, r4);
                    if (r4 != 0) {
                        r10 = (Integer) r4.e();
                    } else {
                        r10 = th;
                    }
                    iF = androidx.databinding.z.F(r10);
                } else {
                    iF = 0;
                }
                if ((j10 & 25088) != 0) {
                    if (aVar != null) {
                        r3 = aVar.D;
                    } else {
                        r3 = th;
                    }
                    i10 = iF;
                    R(9, r3);
                    if (r3 != 0) {
                        f7 = r3.b;
                    }
                } else {
                    i10 = iF;
                }
                if ((j10 & 25600) == 0) {
                    obj11 = th;
                } else {
                    if (aVar != null) {
                        r2 = aVar.B;
                    } else {
                        r2 = th;
                    }
                    R(10, r2);
                    if (r2 != 0) {
                        obj11 = (TextColor) r2.e();
                    } else {
                        obj11 = th;
                    }
                }
                if ((j10 & j3) == 0) {
                    f4 = f6;
                    i3 = i8;
                    i2 = i10;
                    r8 = obj11;
                    f3 = f5;
                    r6 = obj10;
                    Object obj112 = obj4;
                    r7 = obj3;
                    r5 = th;
                    j8 = j10;
                    r52 = obj5;
                    i7 = i9;
                    f2 = f7;
                    obj = obj112;
                    r9 = obj9;
                    r13 = obj8;
                    r49 = obj7;
                } else {
                    if (aVar != null) {
                        r0 = aVar.H;
                    } else {
                        r0 = th;
                    }
                    R(11, r0);
                    if (r0 != 0) {
                        Object obj113 = obj3;
                        r5 = (String) r0.e();
                        i2 = i10;
                        j8 = j10;
                        r52 = obj5;
                        obj = obj4;
                        r7 = obj113;
                        f4 = f6;
                        i3 = i8;
                        i7 = i9;
                        f2 = f7;
                        r8 = obj11;
                        f3 = f5;
                        r6 = obj10;
                        r9 = obj9;
                        r13 = obj8;
                        r49 = obj7;
                    } else {
                        f4 = f6;
                        i3 = i8;
                        i2 = i10;
                        r8 = obj11;
                        f3 = f5;
                        r6 = obj10;
                        Object obj114 = obj4;
                        r7 = obj3;
                        r5 = th;
                        j8 = j10;
                        r52 = obj5;
                        i7 = i9;
                        f2 = f7;
                        obj = obj114;
                        r9 = obj9;
                        r13 = obj8;
                        r49 = obj7;
                    }
                }
            } else {
                th = null;
            }
            f6 = 0.0f;
            if ((j2 & 24580) != 0) {
                if (aVar != null) {
                    r18 = aVar.z;
                } else {
                    r18 = th;
                }
                j3 = 26624;
                R(2, r18);
                if (r18 != 0) {
                    obj3 = (String) r18.e();
                }
                if ((j2 & 28672) == 0) {
                    obj4 = th;
                } else {
                    if (aVar != null) {
                        U3 = aVar.U3();
                    } else {
                        U3 = th;
                    }
                    if (U3 != 0) {
                        r17 = U3.f75923i;
                    } else {
                        r17 = th;
                    }
                    R(12, r17);
                    if (r17 != 0) {
                        obj4 = (Map) r17.e();
                    } else {
                        obj4 = th;
                    }
                }
                j9 = j2 & 24584;
                j4 = 25600;
                j5 = 25088;
                if (j9 != 0) {
                    if (aVar != null) {
                        r16 = aVar.f58097f;
                    } else {
                        r16 = th;
                    }
                    R(3, r16);
                    if (r16 != 0) {
                        z = r16.b;
                    } else {
                        z = false;
                    }
                    if (j9 != 0) {
                        if (z) {
                            j11 = 327680;
                        } else {
                            j11 = 163840;
                        }
                        j2 |= j11;
                    }
                    if (z) {
                        i8 = 8;
                    } else {
                        i8 = 0;
                    }
                    if (z) {
                        i4 = 8;
                    }
                    j6 = 24832;
                    if ((j2 & 24592) == 0) {
                        i5 = 0;
                    } else {
                        if (aVar != null) {
                            r12 = aVar.C;
                        } else {
                            r12 = th;
                        }
                        R(4, r12);
                        if (r12 != 0) {
                            i5 = r12.b;
                        } else {
                            i5 = 0;
                        }
                    }
                    j7 = 24576;
                    if ((j2 & 24608) == 0) {
                        obj2 = th;
                    } else {
                        if (aVar != null) {
                            r15 = aVar.y;
                        } else {
                            r15 = th;
                        }
                        R(5, r15);
                        if (r15 != 0) {
                            obj2 = (String) r15.e();
                        } else {
                            obj2 = th;
                        }
                    }
                    if ((j2 & 24768) != 0) {
                        if (aVar != null) {
                            drawable = aVar.t;
                            if (drawable != null) {
                                Intrinsics.l("placeHolderImageRes");
                                throw th;
                            }
                            ObservableInt observableInt5 = aVar.f58098g;
                            ObservableField observableField5 = aVar.f58095d;
                            i9 = aVar.f58099h;
                            r11 = observableField5;
                            obj12 = drawable;
                            r14 = observableInt5;
                        } else {
                            Throwable th118 = th;
                            Throwable th119 = th118;
                            r14 = th119;
                            i9 = 0;
                            r11 = th118;
                            obj12 = th119;
                        }
                        j10 = j2;
                        R(6, r14);
                        R(7, r11);
                        if (r14 != 0) {
                            i6 = r14.b;
                        } else {
                            i6 = 0;
                        }
                        if (r11 != 0) {
                            obj6 = (String) r11.e();
                            obj5 = obj12;
                        } else {
                            obj6 = th;
                            obj5 = obj12;
                        }
                    } else {
                        j10 = j2;
                        Throwable th1110 = th;
                        obj5 = th1110;
                        i6 = 0;
                        i9 = 0;
                        obj6 = th1110;
                    }
                    if ((j10 & 24576) != 0) {
                        i6 = i6;
                        obj7 = obj6;
                        Throwable th1111 = th;
                        Throwable th1112 = th1111;
                        obj8 = th1112;
                        obj10 = th1111;
                        obj9 = th1112;
                    } else {
                        i6 = i6;
                        obj7 = obj6;
                        Throwable th1113 = th;
                        Throwable th1114 = th1113;
                        obj8 = th1114;
                        obj10 = th1113;
                        obj9 = th1114;
                    }
                    if ((j10 & 24832) != 0) {
                        if (aVar != null) {
                            r4 = aVar.A;
                        } else {
                            r4 = th;
                        }
                        R(8, r4);
                        if (r4 != 0) {
                            r10 = (Integer) r4.e();
                        } else {
                            r10 = th;
                        }
                        iF = androidx.databinding.z.F(r10);
                    } else {
                        iF = 0;
                    }
                    if ((j10 & 25088) != 0) {
                        if (aVar != null) {
                            r3 = aVar.D;
                        } else {
                            r3 = th;
                        }
                        i10 = iF;
                        R(9, r3);
                        if (r3 != 0) {
                            f7 = r3.b;
                        }
                    } else {
                        i10 = iF;
                    }
                    if ((j10 & 25600) == 0) {
                        obj11 = th;
                    } else {
                        if (aVar != null) {
                            r2 = aVar.B;
                        } else {
                            r2 = th;
                        }
                        R(10, r2);
                        if (r2 != 0) {
                            obj11 = (TextColor) r2.e();
                        } else {
                            obj11 = th;
                        }
                    }
                    if ((j10 & j3) == 0) {
                        f4 = f6;
                        i3 = i8;
                        i2 = i10;
                        r8 = obj11;
                        f3 = f5;
                        r6 = obj10;
                        Object obj115 = obj4;
                        r7 = obj3;
                        r5 = th;
                        j8 = j10;
                        r52 = obj5;
                        i7 = i9;
                        f2 = f7;
                        obj = obj115;
                        r9 = obj9;
                        r13 = obj8;
                        r49 = obj7;
                    } else {
                        if (aVar != null) {
                            r0 = aVar.H;
                        } else {
                            r0 = th;
                        }
                        R(11, r0);
                        if (r0 != 0) {
                            Object obj116 = obj3;
                            r5 = (String) r0.e();
                            i2 = i10;
                            j8 = j10;
                            r52 = obj5;
                            obj = obj4;
                            r7 = obj116;
                            f4 = f6;
                            i3 = i8;
                            i7 = i9;
                            f2 = f7;
                            r8 = obj11;
                            f3 = f5;
                            r6 = obj10;
                            r9 = obj9;
                            r13 = obj8;
                            r49 = obj7;
                        } else {
                            f4 = f6;
                            i3 = i8;
                            i2 = i10;
                            r8 = obj11;
                            f3 = f5;
                            r6 = obj10;
                            Object obj117 = obj4;
                            r7 = obj3;
                            r5 = th;
                            j8 = j10;
                            r52 = obj5;
                            i7 = i9;
                            f2 = f7;
                            obj = obj117;
                            r9 = obj9;
                            r13 = obj8;
                            r49 = obj7;
                        }
                    }
                } else {
                    i8 = 0;
                }
                i4 = 0;
                j6 = 24832;
                if ((j2 & 24592) == 0) {
                    i5 = 0;
                } else {
                    if (aVar != null) {
                        r12 = aVar.C;
                    } else {
                        r12 = th;
                    }
                    R(4, r12);
                    if (r12 != 0) {
                        i5 = r12.b;
                    } else {
                        i5 = 0;
                    }
                }
                j7 = 24576;
                if ((j2 & 24608) == 0) {
                    obj2 = th;
                } else {
                    if (aVar != null) {
                        r15 = aVar.y;
                    } else {
                        r15 = th;
                    }
                    R(5, r15);
                    if (r15 != 0) {
                        obj2 = (String) r15.e();
                    } else {
                        obj2 = th;
                    }
                }
                if ((j2 & 24768) != 0) {
                    if (aVar != null) {
                        drawable = aVar.t;
                        if (drawable != null) {
                            Intrinsics.l("placeHolderImageRes");
                            throw th;
                        }
                        ObservableInt observableInt6 = aVar.f58098g;
                        ObservableField observableField6 = aVar.f58095d;
                        i9 = aVar.f58099h;
                        r11 = observableField6;
                        obj12 = drawable;
                        r14 = observableInt6;
                    } else {
                        Throwable th1115 = th;
                        Throwable th1116 = th1115;
                        r14 = th1116;
                        i9 = 0;
                        r11 = th1115;
                        obj12 = th1116;
                    }
                    j10 = j2;
                    R(6, r14);
                    R(7, r11);
                    if (r14 != 0) {
                        i6 = r14.b;
                    } else {
                        i6 = 0;
                    }
                    if (r11 != 0) {
                        obj6 = (String) r11.e();
                        obj5 = obj12;
                    } else {
                        obj6 = th;
                        obj5 = obj12;
                    }
                } else {
                    j10 = j2;
                    Throwable th1117 = th;
                    obj5 = th1117;
                    i6 = 0;
                    i9 = 0;
                    obj6 = th1117;
                }
                if ((j10 & 24576) != 0) {
                    i6 = i6;
                    obj7 = obj6;
                    Throwable th1118 = th;
                    Throwable th1119 = th1118;
                    obj8 = th1119;
                    obj10 = th1118;
                    obj9 = th1119;
                } else {
                    i6 = i6;
                    obj7 = obj6;
                    Throwable th11110 = th;
                    Throwable th11111 = th11110;
                    obj8 = th11111;
                    obj10 = th11110;
                    obj9 = th11111;
                }
                if ((j10 & 24832) != 0) {
                    if (aVar != null) {
                        r4 = aVar.A;
                    } else {
                        r4 = th;
                    }
                    R(8, r4);
                    if (r4 != 0) {
                        r10 = (Integer) r4.e();
                    } else {
                        r10 = th;
                    }
                    iF = androidx.databinding.z.F(r10);
                } else {
                    iF = 0;
                }
                if ((j10 & 25088) != 0) {
                    if (aVar != null) {
                        r3 = aVar.D;
                    } else {
                        r3 = th;
                    }
                    i10 = iF;
                    R(9, r3);
                    if (r3 != 0) {
                        f7 = r3.b;
                    }
                } else {
                    i10 = iF;
                }
                if ((j10 & 25600) == 0) {
                    obj11 = th;
                } else {
                    if (aVar != null) {
                        r2 = aVar.B;
                    } else {
                        r2 = th;
                    }
                    R(10, r2);
                    if (r2 != 0) {
                        obj11 = (TextColor) r2.e();
                    } else {
                        obj11 = th;
                    }
                }
                if ((j10 & j3) == 0) {
                    f4 = f6;
                    i3 = i8;
                    i2 = i10;
                    r8 = obj11;
                    f3 = f5;
                    r6 = obj10;
                    Object obj118 = obj4;
                    r7 = obj3;
                    r5 = th;
                    j8 = j10;
                    r52 = obj5;
                    i7 = i9;
                    f2 = f7;
                    obj = obj118;
                    r9 = obj9;
                    r13 = obj8;
                    r49 = obj7;
                } else {
                    if (aVar != null) {
                        r0 = aVar.H;
                    } else {
                        r0 = th;
                    }
                    R(11, r0);
                    if (r0 != 0) {
                        Object obj119 = obj3;
                        r5 = (String) r0.e();
                        i2 = i10;
                        j8 = j10;
                        r52 = obj5;
                        obj = obj4;
                        r7 = obj119;
                        f4 = f6;
                        i3 = i8;
                        i7 = i9;
                        f2 = f7;
                        r8 = obj11;
                        f3 = f5;
                        r6 = obj10;
                        r9 = obj9;
                        r13 = obj8;
                        r49 = obj7;
                    } else {
                        f4 = f6;
                        i3 = i8;
                        i2 = i10;
                        r8 = obj11;
                        f3 = f5;
                        r6 = obj10;
                        Object obj1110 = obj4;
                        r7 = obj3;
                        r5 = th;
                        j8 = j10;
                        r52 = obj5;
                        i7 = i9;
                        f2 = f7;
                        obj = obj1110;
                        r9 = obj9;
                        r13 = obj8;
                        r49 = obj7;
                    }
                }
            } else {
                j3 = 26624;
            }
            obj3 = th;
            if ((j2 & 28672) == 0) {
                obj4 = th;
            } else {
                if (aVar != null) {
                    U3 = aVar.U3();
                } else {
                    U3 = th;
                }
                if (U3 != 0) {
                    r17 = U3.f75923i;
                } else {
                    r17 = th;
                }
                R(12, r17);
                if (r17 != 0) {
                    obj4 = (Map) r17.e();
                } else {
                    obj4 = th;
                }
            }
            j9 = j2 & 24584;
            j4 = 25600;
            j5 = 25088;
            if (j9 != 0) {
                if (aVar != null) {
                    r16 = aVar.f58097f;
                } else {
                    r16 = th;
                }
                R(3, r16);
                if (r16 != 0) {
                    z = r16.b;
                } else {
                    z = false;
                }
                if (j9 != 0) {
                    if (z) {
                        j11 = 327680;
                    } else {
                        j11 = 163840;
                    }
                    j2 |= j11;
                }
                if (z) {
                    i8 = 8;
                } else {
                    i8 = 0;
                }
                if (z) {
                    i4 = 8;
                }
                j6 = 24832;
                if ((j2 & 24592) == 0) {
                    i5 = 0;
                } else {
                    if (aVar != null) {
                        r12 = aVar.C;
                    } else {
                        r12 = th;
                    }
                    R(4, r12);
                    if (r12 != 0) {
                        i5 = r12.b;
                    } else {
                        i5 = 0;
                    }
                }
                j7 = 24576;
                if ((j2 & 24608) == 0) {
                    obj2 = th;
                } else {
                    if (aVar != null) {
                        r15 = aVar.y;
                    } else {
                        r15 = th;
                    }
                    R(5, r15);
                    if (r15 != 0) {
                        obj2 = (String) r15.e();
                    } else {
                        obj2 = th;
                    }
                }
                if ((j2 & 24768) != 0) {
                    if (aVar != null) {
                        drawable = aVar.t;
                        if (drawable != null) {
                            Intrinsics.l("placeHolderImageRes");
                            throw th;
                        }
                        ObservableInt observableInt7 = aVar.f58098g;
                        ObservableField observableField7 = aVar.f58095d;
                        i9 = aVar.f58099h;
                        r11 = observableField7;
                        obj12 = drawable;
                        r14 = observableInt7;
                    } else {
                        Throwable th11112 = th;
                        Throwable th11113 = th11112;
                        r14 = th11113;
                        i9 = 0;
                        r11 = th11112;
                        obj12 = th11113;
                    }
                    j10 = j2;
                    R(6, r14);
                    R(7, r11);
                    if (r14 != 0) {
                        i6 = r14.b;
                    } else {
                        i6 = 0;
                    }
                    if (r11 != 0) {
                        obj6 = (String) r11.e();
                        obj5 = obj12;
                    } else {
                        obj6 = th;
                        obj5 = obj12;
                    }
                } else {
                    j10 = j2;
                    Throwable th11114 = th;
                    obj5 = th11114;
                    i6 = 0;
                    i9 = 0;
                    obj6 = th11114;
                }
                if ((j10 & 24576) != 0) {
                    i6 = i6;
                    obj7 = obj6;
                    Throwable th11115 = th;
                    Throwable th11116 = th11115;
                    obj8 = th11116;
                    obj10 = th11115;
                    obj9 = th11116;
                } else {
                    i6 = i6;
                    obj7 = obj6;
                    Throwable th11117 = th;
                    Throwable th11118 = th11117;
                    obj8 = th11118;
                    obj10 = th11117;
                    obj9 = th11118;
                }
                if ((j10 & 24832) != 0) {
                    if (aVar != null) {
                        r4 = aVar.A;
                    } else {
                        r4 = th;
                    }
                    R(8, r4);
                    if (r4 != 0) {
                        r10 = (Integer) r4.e();
                    } else {
                        r10 = th;
                    }
                    iF = androidx.databinding.z.F(r10);
                } else {
                    iF = 0;
                }
                if ((j10 & 25088) != 0) {
                    if (aVar != null) {
                        r3 = aVar.D;
                    } else {
                        r3 = th;
                    }
                    i10 = iF;
                    R(9, r3);
                    if (r3 != 0) {
                        f7 = r3.b;
                    }
                } else {
                    i10 = iF;
                }
                if ((j10 & 25600) == 0) {
                    obj11 = th;
                } else {
                    if (aVar != null) {
                        r2 = aVar.B;
                    } else {
                        r2 = th;
                    }
                    R(10, r2);
                    if (r2 != 0) {
                        obj11 = (TextColor) r2.e();
                    } else {
                        obj11 = th;
                    }
                }
                if ((j10 & j3) == 0) {
                    f4 = f6;
                    i3 = i8;
                    i2 = i10;
                    r8 = obj11;
                    f3 = f5;
                    r6 = obj10;
                    Object obj1111 = obj4;
                    r7 = obj3;
                    r5 = th;
                    j8 = j10;
                    r52 = obj5;
                    i7 = i9;
                    f2 = f7;
                    obj = obj1111;
                    r9 = obj9;
                    r13 = obj8;
                    r49 = obj7;
                } else {
                    if (aVar != null) {
                        r0 = aVar.H;
                    } else {
                        r0 = th;
                    }
                    R(11, r0);
                    if (r0 != 0) {
                        Object obj1112 = obj3;
                        r5 = (String) r0.e();
                        i2 = i10;
                        j8 = j10;
                        r52 = obj5;
                        obj = obj4;
                        r7 = obj1112;
                        f4 = f6;
                        i3 = i8;
                        i7 = i9;
                        f2 = f7;
                        r8 = obj11;
                        f3 = f5;
                        r6 = obj10;
                        r9 = obj9;
                        r13 = obj8;
                        r49 = obj7;
                    } else {
                        f4 = f6;
                        i3 = i8;
                        i2 = i10;
                        r8 = obj11;
                        f3 = f5;
                        r6 = obj10;
                        Object obj1113 = obj4;
                        r7 = obj3;
                        r5 = th;
                        j8 = j10;
                        r52 = obj5;
                        i7 = i9;
                        f2 = f7;
                        obj = obj1113;
                        r9 = obj9;
                        r13 = obj8;
                        r49 = obj7;
                    }
                }
            } else {
                i8 = 0;
            }
            i4 = 0;
            j6 = 24832;
            if ((j2 & 24592) == 0) {
                i5 = 0;
            } else {
                if (aVar != null) {
                    r12 = aVar.C;
                } else {
                    r12 = th;
                }
                R(4, r12);
                if (r12 != 0) {
                    i5 = r12.b;
                } else {
                    i5 = 0;
                }
            }
            j7 = 24576;
            if ((j2 & 24608) == 0) {
                obj2 = th;
            } else {
                if (aVar != null) {
                    r15 = aVar.y;
                } else {
                    r15 = th;
                }
                R(5, r15);
                if (r15 != 0) {
                    obj2 = (String) r15.e();
                } else {
                    obj2 = th;
                }
            }
            if ((j2 & 24768) != 0) {
                if (aVar != null) {
                    drawable = aVar.t;
                    if (drawable != null) {
                        Intrinsics.l("placeHolderImageRes");
                        throw th;
                    }
                    ObservableInt observableInt8 = aVar.f58098g;
                    ObservableField observableField8 = aVar.f58095d;
                    i9 = aVar.f58099h;
                    r11 = observableField8;
                    obj12 = drawable;
                    r14 = observableInt8;
                } else {
                    Throwable th11119 = th;
                    Throwable th111110 = th11119;
                    r14 = th111110;
                    i9 = 0;
                    r11 = th11119;
                    obj12 = th111110;
                }
                j10 = j2;
                R(6, r14);
                R(7, r11);
                if (r14 != 0) {
                    i6 = r14.b;
                } else {
                    i6 = 0;
                }
                if (r11 != 0) {
                    obj6 = (String) r11.e();
                    obj5 = obj12;
                } else {
                    obj6 = th;
                    obj5 = obj12;
                }
            } else {
                j10 = j2;
                Throwable th111111 = th;
                obj5 = th111111;
                i6 = 0;
                i9 = 0;
                obj6 = th111111;
            }
            if ((j10 & 24576) != 0) {
                i6 = i6;
                obj7 = obj6;
                Throwable th111112 = th;
                Throwable th111113 = th111112;
                obj8 = th111113;
                obj10 = th111112;
                obj9 = th111113;
            } else {
                i6 = i6;
                obj7 = obj6;
                Throwable th111114 = th;
                Throwable th111115 = th111114;
                obj8 = th111115;
                obj10 = th111114;
                obj9 = th111115;
            }
            if ((j10 & 24832) != 0) {
                if (aVar != null) {
                    r4 = aVar.A;
                } else {
                    r4 = th;
                }
                R(8, r4);
                if (r4 != 0) {
                    r10 = (Integer) r4.e();
                } else {
                    r10 = th;
                }
                iF = androidx.databinding.z.F(r10);
            } else {
                iF = 0;
            }
            if ((j10 & 25088) != 0) {
                if (aVar != null) {
                    r3 = aVar.D;
                } else {
                    r3 = th;
                }
                i10 = iF;
                R(9, r3);
                if (r3 != 0) {
                    f7 = r3.b;
                }
            } else {
                i10 = iF;
            }
            if ((j10 & 25600) == 0) {
                obj11 = th;
            } else {
                if (aVar != null) {
                    r2 = aVar.B;
                } else {
                    r2 = th;
                }
                R(10, r2);
                if (r2 != 0) {
                    obj11 = (TextColor) r2.e();
                } else {
                    obj11 = th;
                }
            }
            if ((j10 & j3) == 0) {
                f4 = f6;
                i3 = i8;
                i2 = i10;
                r8 = obj11;
                f3 = f5;
                r6 = obj10;
                Object obj1114 = obj4;
                r7 = obj3;
                r5 = th;
                j8 = j10;
                r52 = obj5;
                i7 = i9;
                f2 = f7;
                obj = obj1114;
                r9 = obj9;
                r13 = obj8;
                r49 = obj7;
            } else {
                if (aVar != null) {
                    r0 = aVar.H;
                } else {
                    r0 = th;
                }
                R(11, r0);
                if (r0 != 0) {
                    Object obj1115 = obj3;
                    r5 = (String) r0.e();
                    i2 = i10;
                    j8 = j10;
                    r52 = obj5;
                    obj = obj4;
                    r7 = obj1115;
                    f4 = f6;
                    i3 = i8;
                    i7 = i9;
                    f2 = f7;
                    r8 = obj11;
                    f3 = f5;
                    r6 = obj10;
                    r9 = obj9;
                    r13 = obj8;
                    r49 = obj7;
                } else {
                    f4 = f6;
                    i3 = i8;
                    i2 = i10;
                    r8 = obj11;
                    f3 = f5;
                    r6 = obj10;
                    Object obj1116 = obj4;
                    r7 = obj3;
                    r5 = th;
                    j8 = j10;
                    r52 = obj5;
                    i7 = i9;
                    f2 = f7;
                    obj = obj1116;
                    r9 = obj9;
                    r13 = obj8;
                    r49 = obj7;
                }
            }
        } else {
            j3 = 26624;
            j4 = 25600;
            j5 = 25088;
            j6 = 24832;
            j7 = 24576;
            f2 = 0.0f;
            r5 = 0;
            r6 = 0;
            r7 = 0;
            r8 = 0;
            r9 = 0;
            obj = null;
            r13 = 0;
            obj2 = null;
            r49 = 0;
            r52 = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            j8 = j2;
            f3 = 0.0f;
            f4 = 0.0f;
        }
        if ((j8 & j3) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.w, r5, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
        if ((j8 & j7) != 0) {
            com.facebook.appevents.c.o0(this.x, r9);
            com.facebook.appevents.c.o0(this.y, r9);
            com.facebook.appevents.c.o0(this.z, r13);
            com.facebook.appevents.c.o0(this.D, r6);
        }
        if ((j8 & j5) != 0) {
            kotlin.jvm.internal.m.i0(this.z, f2);
        }
        if ((j8 & 24577) != 0) {
            kotlin.jvm.internal.m.f0(this.z, f3);
        }
        if ((j8 & 24578) != 0) {
            kotlin.jvm.internal.m.e0(this.z, f4);
        }
        if ((j8 & 24580) != 0) {
            com.bumptech.glide.d.y0(this.A, r7);
            com.bumptech.glide.d.y0(this.B, r7);
        }
        if ((j8 & j4) != 0) {
            com.facebook.appevents.c.e0(this.A, r8);
        }
        if ((j8 & 24584) != 0) {
            kotlin.jvm.internal.m.d(this.A, i3);
            kotlin.jvm.internal.m.d(this.B, i4);
        }
        if ((j8 & j6) != 0) {
            this.B.setTextColor(i2);
        }
        if ((j8 & 24592) != 0) {
            com.facebook.appevents.c.k0(this.C, i5);
        }
        if ((j8 & 24608) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.C, obj2, BucketKey$BucketKeyValue.MODERATE_LOW);
        }
        if ((j8 & 28672) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.x(this.D, obj);
        }
        if ((j8 & 24768) != 0) {
            in.swiggy.android.commonsui.bindingadapters.u.v(this.D, r49, i6, i7, r52, "ExternalWidgetLottieBanner", null, null, null, null, null, Boolean.FALSE);
        }
        if ((j8 & 16384) != 0) {
            DLSLottieAnimationView dLSLottieAnimationView = this.D;
            com.facebook.appevents.c.W(dLSLottieAnimationView, null, dLSLottieAnimationView.getResources().getString(in.swiggy.android.commonapp.m.image), null, null, null);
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
            this.I = 16384L;
        }
        C();
    }
}
