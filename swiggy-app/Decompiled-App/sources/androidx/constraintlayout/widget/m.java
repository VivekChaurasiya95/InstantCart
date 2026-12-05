package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import java.util.Arrays;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public static final SparseIntArray q0;
    public int A;
    public int B;
    public float C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public float U;
    public float V;
    public int W;
    public int X;
    public int Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9495a;
    public int a0;
    public boolean b;
    public int b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9496c;
    public int c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9497d;
    public int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9498e;
    public float e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9499f;
    public float f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9500g;
    public int g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9501h;
    public int h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9502i;
    public int i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9503j;
    public int[] j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9504k;
    public String k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9505l;
    public String l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f9506m;
    public boolean m0;
    public int n;
    public boolean n0;
    public int o;
    public boolean o0;
    public int p;
    public int p0;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public float x;
    public float y;
    public String z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        q0 = sparseIntArray;
        sparseIntArray.append(u.Layout_layout_constraintLeft_toLeftOf, 24);
        sparseIntArray.append(u.Layout_layout_constraintLeft_toRightOf, 25);
        sparseIntArray.append(u.Layout_layout_constraintRight_toLeftOf, 28);
        sparseIntArray.append(u.Layout_layout_constraintRight_toRightOf, 29);
        sparseIntArray.append(u.Layout_layout_constraintTop_toTopOf, 35);
        sparseIntArray.append(u.Layout_layout_constraintTop_toBottomOf, 34);
        sparseIntArray.append(u.Layout_layout_constraintBottom_toTopOf, 4);
        sparseIntArray.append(u.Layout_layout_constraintBottom_toBottomOf, 3);
        sparseIntArray.append(u.Layout_layout_constraintBaseline_toBaselineOf, 1);
        sparseIntArray.append(u.Layout_layout_editor_absoluteX, 6);
        sparseIntArray.append(u.Layout_layout_editor_absoluteY, 7);
        sparseIntArray.append(u.Layout_layout_constraintGuide_begin, 17);
        sparseIntArray.append(u.Layout_layout_constraintGuide_end, 18);
        sparseIntArray.append(u.Layout_layout_constraintGuide_percent, 19);
        sparseIntArray.append(u.Layout_guidelineUseRtl, 90);
        sparseIntArray.append(u.Layout_android_orientation, 26);
        sparseIntArray.append(u.Layout_layout_constraintStart_toEndOf, 31);
        sparseIntArray.append(u.Layout_layout_constraintStart_toStartOf, 32);
        sparseIntArray.append(u.Layout_layout_constraintEnd_toStartOf, 10);
        sparseIntArray.append(u.Layout_layout_constraintEnd_toEndOf, 9);
        sparseIntArray.append(u.Layout_layout_goneMarginLeft, 13);
        sparseIntArray.append(u.Layout_layout_goneMarginTop, 16);
        sparseIntArray.append(u.Layout_layout_goneMarginRight, 14);
        sparseIntArray.append(u.Layout_layout_goneMarginBottom, 11);
        sparseIntArray.append(u.Layout_layout_goneMarginStart, 15);
        sparseIntArray.append(u.Layout_layout_goneMarginEnd, 12);
        sparseIntArray.append(u.Layout_layout_constraintVertical_weight, 38);
        sparseIntArray.append(u.Layout_layout_constraintHorizontal_weight, 37);
        sparseIntArray.append(u.Layout_layout_constraintHorizontal_chainStyle, 39);
        sparseIntArray.append(u.Layout_layout_constraintVertical_chainStyle, 40);
        sparseIntArray.append(u.Layout_layout_constraintHorizontal_bias, 20);
        sparseIntArray.append(u.Layout_layout_constraintVertical_bias, 36);
        sparseIntArray.append(u.Layout_layout_constraintDimensionRatio, 5);
        sparseIntArray.append(u.Layout_layout_constraintLeft_creator, 91);
        sparseIntArray.append(u.Layout_layout_constraintTop_creator, 91);
        sparseIntArray.append(u.Layout_layout_constraintRight_creator, 91);
        sparseIntArray.append(u.Layout_layout_constraintBottom_creator, 91);
        sparseIntArray.append(u.Layout_layout_constraintBaseline_creator, 91);
        sparseIntArray.append(u.Layout_android_layout_marginLeft, 23);
        sparseIntArray.append(u.Layout_android_layout_marginRight, 27);
        sparseIntArray.append(u.Layout_android_layout_marginStart, 30);
        sparseIntArray.append(u.Layout_android_layout_marginEnd, 8);
        sparseIntArray.append(u.Layout_android_layout_marginTop, 33);
        sparseIntArray.append(u.Layout_android_layout_marginBottom, 2);
        sparseIntArray.append(u.Layout_android_layout_width, 22);
        sparseIntArray.append(u.Layout_android_layout_height, 21);
        sparseIntArray.append(u.Layout_layout_constraintWidth, 41);
        sparseIntArray.append(u.Layout_layout_constraintHeight, 42);
        sparseIntArray.append(u.Layout_layout_constrainedWidth, 87);
        sparseIntArray.append(u.Layout_layout_constrainedHeight, 88);
        sparseIntArray.append(u.Layout_layout_wrapBehaviorInParent, 76);
        sparseIntArray.append(u.Layout_layout_constraintCircle, 61);
        sparseIntArray.append(u.Layout_layout_constraintCircleRadius, 62);
        sparseIntArray.append(u.Layout_layout_constraintCircleAngle, 63);
        sparseIntArray.append(u.Layout_layout_constraintWidth_percent, 69);
        sparseIntArray.append(u.Layout_layout_constraintHeight_percent, 70);
        sparseIntArray.append(u.Layout_chainUseRtl, 71);
        sparseIntArray.append(u.Layout_barrierDirection, 72);
        sparseIntArray.append(u.Layout_barrierMargin, 73);
        sparseIntArray.append(u.Layout_constraint_referenced_ids, 74);
        sparseIntArray.append(u.Layout_barrierAllowsGoneWidgets, 75);
        sparseIntArray.append(u.Layout_layout_constraintWidth_max, 84);
        sparseIntArray.append(u.Layout_layout_constraintWidth_min, 86);
        sparseIntArray.append(u.Layout_layout_constraintWidth_max, 83);
        sparseIntArray.append(u.Layout_layout_constraintHeight_min, 85);
        sparseIntArray.append(u.Layout_layout_constraintWidth, 87);
        sparseIntArray.append(u.Layout_layout_constraintHeight, 88);
        sparseIntArray.append(u.ConstraintLayout_Layout_layout_constraintTag, 89);
        sparseIntArray.append(u.Layout_guidelineUseRtl, 90);
    }

    public final void a(m mVar) {
        this.f9495a = mVar.f9495a;
        this.f9496c = mVar.f9496c;
        this.b = mVar.b;
        this.f9497d = mVar.f9497d;
        this.f9498e = mVar.f9498e;
        this.f9499f = mVar.f9499f;
        this.f9500g = mVar.f9500g;
        this.f9501h = mVar.f9501h;
        this.f9502i = mVar.f9502i;
        this.f9503j = mVar.f9503j;
        this.f9504k = mVar.f9504k;
        this.f9505l = mVar.f9505l;
        this.f9506m = mVar.f9506m;
        this.n = mVar.n;
        this.o = mVar.o;
        this.p = mVar.p;
        this.q = mVar.q;
        this.r = mVar.r;
        this.s = mVar.s;
        this.t = mVar.t;
        this.u = mVar.u;
        this.v = mVar.v;
        this.w = mVar.w;
        this.x = mVar.x;
        this.y = mVar.y;
        this.z = mVar.z;
        this.A = mVar.A;
        this.B = mVar.B;
        this.C = mVar.C;
        this.D = mVar.D;
        this.E = mVar.E;
        this.F = mVar.F;
        this.G = mVar.G;
        this.H = mVar.H;
        this.I = mVar.I;
        this.J = mVar.J;
        this.K = mVar.K;
        this.L = mVar.L;
        this.M = mVar.M;
        this.N = mVar.N;
        this.O = mVar.O;
        this.P = mVar.P;
        this.Q = mVar.Q;
        this.R = mVar.R;
        this.S = mVar.S;
        this.T = mVar.T;
        this.U = mVar.U;
        this.V = mVar.V;
        this.W = mVar.W;
        this.X = mVar.X;
        this.Y = mVar.Y;
        this.Z = mVar.Z;
        this.a0 = mVar.a0;
        this.b0 = mVar.b0;
        this.c0 = mVar.c0;
        this.d0 = mVar.d0;
        this.e0 = mVar.e0;
        this.f0 = mVar.f0;
        this.g0 = mVar.g0;
        this.h0 = mVar.h0;
        this.i0 = mVar.i0;
        this.l0 = mVar.l0;
        int[] iArr = mVar.j0;
        if (iArr == null || mVar.k0 != null) {
            this.j0 = null;
        } else {
            this.j0 = Arrays.copyOf(iArr, iArr.length);
        }
        this.k0 = mVar.k0;
        this.m0 = mVar.m0;
        this.n0 = mVar.n0;
        this.o0 = mVar.o0;
        this.p0 = mVar.p0;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.Layout);
        this.b = true;
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray = q0;
            int i3 = sparseIntArray.get(index);
            switch (i3) {
                case 1:
                    this.q = q.r(typedArrayObtainStyledAttributes, index, this.q);
                    break;
                case 2:
                    this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                    break;
                case 3:
                    this.p = q.r(typedArrayObtainStyledAttributes, index, this.p);
                    break;
                case 4:
                    this.o = q.r(typedArrayObtainStyledAttributes, index, this.o);
                    break;
                case 5:
                    this.z = typedArrayObtainStyledAttributes.getString(index);
                    break;
                case 6:
                    this.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.D);
                    break;
                case 7:
                    this.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                    break;
                case 8:
                    this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                    break;
                case 9:
                    this.w = q.r(typedArrayObtainStyledAttributes, index, this.w);
                    break;
                case 10:
                    this.v = q.r(typedArrayObtainStyledAttributes, index, this.v);
                    break;
                case 11:
                    this.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                    break;
                case 12:
                    this.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.R);
                    break;
                case 13:
                    this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                    break;
                case 14:
                    this.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.P);
                    break;
                case 15:
                    this.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.S);
                    break;
                case 16:
                    this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                    break;
                case 17:
                    this.f9498e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f9498e);
                    break;
                case 18:
                    this.f9499f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f9499f);
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    this.f9500g = typedArrayObtainStyledAttributes.getFloat(index, this.f9500g);
                    break;
                case 20:
                    this.x = typedArrayObtainStyledAttributes.getFloat(index, this.x);
                    break;
                case 21:
                    this.f9497d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f9497d);
                    break;
                case 22:
                    this.f9496c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f9496c);
                    break;
                case 23:
                    this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                    break;
                case 24:
                    this.f9502i = q.r(typedArrayObtainStyledAttributes, index, this.f9502i);
                    break;
                case 25:
                    this.f9503j = q.r(typedArrayObtainStyledAttributes, index, this.f9503j);
                    break;
                case 26:
                    this.F = typedArrayObtainStyledAttributes.getInt(index, this.F);
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                    break;
                case 28:
                    this.f9504k = q.r(typedArrayObtainStyledAttributes, index, this.f9504k);
                    break;
                case 29:
                    this.f9505l = q.r(typedArrayObtainStyledAttributes, index, this.f9505l);
                    break;
                case 30:
                    this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                    break;
                case 31:
                    this.t = q.r(typedArrayObtainStyledAttributes, index, this.t);
                    break;
                case 32:
                    this.u = q.r(typedArrayObtainStyledAttributes, index, this.u);
                    break;
                case 33:
                    this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                    break;
                case 34:
                    this.n = q.r(typedArrayObtainStyledAttributes, index, this.n);
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    this.f9506m = q.r(typedArrayObtainStyledAttributes, index, this.f9506m);
                    break;
                case 36:
                    this.y = typedArrayObtainStyledAttributes.getFloat(index, this.y);
                    break;
                case 37:
                    this.V = typedArrayObtainStyledAttributes.getFloat(index, this.V);
                    break;
                case 38:
                    this.U = typedArrayObtainStyledAttributes.getFloat(index, this.U);
                    break;
                case 39:
                    this.W = typedArrayObtainStyledAttributes.getInt(index, this.W);
                    break;
                case 40:
                    this.X = typedArrayObtainStyledAttributes.getInt(index, this.X);
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    q.s(this, typedArrayObtainStyledAttributes, index, 0);
                    break;
                case 42:
                    q.s(this, typedArrayObtainStyledAttributes, index, 1);
                    break;
                default:
                    switch (i3) {
                        case 61:
                            this.A = q.r(typedArrayObtainStyledAttributes, index, this.A);
                            break;
                        case 62:
                            this.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.B);
                            break;
                        case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                            this.C = typedArrayObtainStyledAttributes.getFloat(index, this.C);
                            break;
                        default:
                            switch (i3) {
                                case 69:
                                    this.e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                                    this.f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                    break;
                                case 71:
                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                    break;
                                case 72:
                                    this.g0 = typedArrayObtainStyledAttributes.getInt(index, this.g0);
                                    break;
                                case 73:
                                    this.h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.h0);
                                    break;
                                case 74:
                                    this.k0 = typedArrayObtainStyledAttributes.getString(index);
                                    break;
                                case 75:
                                    this.o0 = typedArrayObtainStyledAttributes.getBoolean(index, this.o0);
                                    break;
                                case 76:
                                    this.p0 = typedArrayObtainStyledAttributes.getInt(index, this.p0);
                                    break;
                                case 77:
                                    this.r = q.r(typedArrayObtainStyledAttributes, index, this.r);
                                    break;
                                case 78:
                                    this.s = q.r(typedArrayObtainStyledAttributes, index, this.s);
                                    break;
                                case 79:
                                    this.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.T);
                                    break;
                                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                                    this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                                    break;
                                case 81:
                                    this.Y = typedArrayObtainStyledAttributes.getInt(index, this.Y);
                                    break;
                                case 82:
                                    this.Z = typedArrayObtainStyledAttributes.getInt(index, this.Z);
                                    break;
                                case 83:
                                    this.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.b0);
                                    break;
                                case 84:
                                    this.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.a0);
                                    break;
                                case 85:
                                    this.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.d0);
                                    break;
                                case 86:
                                    this.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.c0);
                                    break;
                                case 87:
                                    this.m0 = typedArrayObtainStyledAttributes.getBoolean(index, this.m0);
                                    break;
                                case 88:
                                    this.n0 = typedArrayObtainStyledAttributes.getBoolean(index, this.n0);
                                    break;
                                case 89:
                                    this.l0 = typedArrayObtainStyledAttributes.getString(index);
                                    break;
                                case 90:
                                    this.f9501h = typedArrayObtainStyledAttributes.getBoolean(index, this.f9501h);
                                    break;
                                case 91:
                                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                    break;
                                default:
                                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
