package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.2.0-alpha04";
    private static v sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<b> mConstraintHelpers;
    protected j mConstraintLayoutSpec;
    private q mConstraintSet;
    private int mConstraintSetId;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected androidx.constraintlayout.core.widgets.f mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    f mMeasurer;
    private androidx.constraintlayout.core.d mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private ArrayList<g> mModifiers;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<androidx.constraintlayout.core.widgets.e> mTempMapIdToWidget;

    public ConstraintLayout(Context context) {
        super(context);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.core.widgets.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new f(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        a(null, 0, 0);
    }

    public static /* synthetic */ androidx.constraintlayout.core.d access$000(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        return null;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static v getSharedValues() {
        if (sSharedValues == null) {
            sSharedValues = new v();
        }
        return sSharedValues;
    }

    public final void a(AttributeSet attributeSet, int i2, int i3) {
        androidx.constraintlayout.core.widgets.f fVar = this.mLayoutWidget;
        fVar.h0 = this;
        f fVar2 = this.mMeasurer;
        fVar.y0 = fVar2;
        fVar.w0.f9115f = fVar2;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.ConstraintLayout_Layout, i2, i3);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i4 = 0; i4 < indexCount; i4++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i4);
                if (index == u.ConstraintLayout_Layout_android_minWidth) {
                    this.mMinWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == u.ConstraintLayout_Layout_android_minHeight) {
                    this.mMinHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == u.ConstraintLayout_Layout_android_maxWidth) {
                    this.mMaxWidth = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == u.ConstraintLayout_Layout_android_maxHeight) {
                    this.mMaxHeight = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == u.ConstraintLayout_Layout_layout_optimizationLevel) {
                    this.mOptimizationLevel = typedArrayObtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == u.ConstraintLayout_Layout_layoutDescription) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == u.ConstraintLayout_Layout_constraintSet) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        q qVar = new q();
                        this.mConstraintSet = qVar;
                        qVar.p(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        androidx.constraintlayout.core.widgets.f fVar3 = this.mLayoutWidget;
        fVar3.H0 = this.mOptimizationLevel;
        androidx.constraintlayout.core.c.q = fVar3.c0(512);
    }

    public void addValueModifier(g gVar) {
        if (this.mModifiers == null) {
            this.mModifiers = new ArrayList<>();
        }
        this.mModifiers.add(gVar);
    }

    /* JADX WARN: Code duplicated, block: B:148:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:75:0x0179  */
    /* JADX WARN: Code duplicated, block: B:78:0x0181  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x02a9 -> B:149:0x02aa). Please report as a decompilation issue!!! */
    public void applyConstraintsFromLayoutParams(boolean z, View view, androidx.constraintlayout.core.widgets.e eVar, e eVar2, SparseArray<androidx.constraintlayout.core.widgets.e> sparseArray) {
        androidx.constraintlayout.core.widgets.e eVar3;
        androidx.constraintlayout.core.widgets.e eVar4;
        androidx.constraintlayout.core.widgets.e eVar5;
        androidx.constraintlayout.core.widgets.e eVar6;
        e eVar7;
        androidx.constraintlayout.core.widgets.e eVar8;
        float f2;
        int i2;
        float fAbs;
        int i3;
        androidx.constraintlayout.core.widgets.e eVar9 = eVar;
        eVar2.a();
        eVar9.i0 = view.getVisibility();
        eVar9.h0 = view;
        if (view instanceof b) {
            ((b) view).k(eVar9, this.mLayoutWidget.z0);
        }
        int i4 = -1;
        if (eVar2.d0) {
            androidx.constraintlayout.core.widgets.j jVar = (androidx.constraintlayout.core.widgets.j) eVar9;
            int i5 = eVar2.m0;
            int i6 = eVar2.n0;
            float f3 = eVar2.o0;
            if (f3 != -1.0f) {
                if (f3 > -1.0f) {
                    jVar.u0 = f3;
                    jVar.v0 = -1;
                    jVar.w0 = -1;
                    return;
                }
                return;
            }
            if (i5 != -1) {
                if (i5 > -1) {
                    jVar.u0 = -1.0f;
                    jVar.v0 = i5;
                    jVar.w0 = -1;
                    return;
                }
                return;
            }
            if (i6 == -1 || i6 <= -1) {
                return;
            }
            jVar.u0 = -1.0f;
            jVar.v0 = -1;
            jVar.w0 = i6;
            return;
        }
        int i7 = eVar2.f0;
        int i8 = eVar2.g0;
        int i9 = eVar2.h0;
        int i10 = eVar2.i0;
        int i11 = eVar2.j0;
        int i12 = eVar2.k0;
        float f4 = eVar2.l0;
        int i13 = eVar2.p;
        if (i13 != -1) {
            androidx.constraintlayout.core.widgets.e eVar10 = sparseArray.get(i13);
            if (eVar10 != null) {
                float f5 = eVar2.r;
                int i14 = eVar2.q;
                ConstraintAnchor$Type constraintAnchor$Type = ConstraintAnchor$Type.CENTER;
                eVar.x(constraintAnchor$Type, eVar10, constraintAnchor$Type, i14, 0);
                eVar9 = eVar;
                eVar9.E = f5;
            }
            eVar8 = eVar9;
            eVar7 = eVar2;
        } else {
            if (i7 != -1) {
                androidx.constraintlayout.core.widgets.e eVar11 = sparseArray.get(i7);
                if (eVar11 != null) {
                    ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.LEFT;
                    eVar.x(constraintAnchor$Type2, eVar11, constraintAnchor$Type2, ((ViewGroup.MarginLayoutParams) eVar2).leftMargin, i11);
                }
            } else if (i8 != -1 && (eVar3 = sparseArray.get(i8)) != null) {
                eVar.x(ConstraintAnchor$Type.LEFT, eVar3, ConstraintAnchor$Type.RIGHT, ((ViewGroup.MarginLayoutParams) eVar2).leftMargin, i11);
            }
            if (i9 != -1) {
                androidx.constraintlayout.core.widgets.e eVar12 = sparseArray.get(i9);
                if (eVar12 != null) {
                    eVar.x(ConstraintAnchor$Type.RIGHT, eVar12, ConstraintAnchor$Type.LEFT, ((ViewGroup.MarginLayoutParams) eVar2).rightMargin, i12);
                }
            } else if (i10 != -1 && (eVar4 = sparseArray.get(i10)) != null) {
                ConstraintAnchor$Type constraintAnchor$Type3 = ConstraintAnchor$Type.RIGHT;
                eVar.x(constraintAnchor$Type3, eVar4, constraintAnchor$Type3, ((ViewGroup.MarginLayoutParams) eVar2).rightMargin, i12);
            }
            int i15 = eVar2.f9453i;
            if (i15 != -1) {
                androidx.constraintlayout.core.widgets.e eVar13 = sparseArray.get(i15);
                if (eVar13 != null) {
                    ConstraintAnchor$Type constraintAnchor$Type4 = ConstraintAnchor$Type.TOP;
                    eVar.x(constraintAnchor$Type4, eVar13, constraintAnchor$Type4, ((ViewGroup.MarginLayoutParams) eVar2).topMargin, eVar2.x);
                }
            } else {
                int i16 = eVar2.f9454j;
                if (i16 != -1 && (eVar5 = sparseArray.get(i16)) != null) {
                    eVar.x(ConstraintAnchor$Type.TOP, eVar5, ConstraintAnchor$Type.BOTTOM, ((ViewGroup.MarginLayoutParams) eVar2).topMargin, eVar2.x);
                }
            }
            int i17 = eVar2.f9455k;
            if (i17 != -1) {
                androidx.constraintlayout.core.widgets.e eVar14 = sparseArray.get(i17);
                if (eVar14 != null) {
                    eVar.x(ConstraintAnchor$Type.BOTTOM, eVar14, ConstraintAnchor$Type.TOP, ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin, eVar2.z);
                }
            } else {
                int i18 = eVar2.f9456l;
                if (i18 != -1 && (eVar6 = sparseArray.get(i18)) != null) {
                    ConstraintAnchor$Type constraintAnchor$Type5 = ConstraintAnchor$Type.BOTTOM;
                    eVar.x(constraintAnchor$Type5, eVar6, constraintAnchor$Type5, ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin, eVar2.z);
                }
            }
            int i19 = eVar2.f9457m;
            if (i19 != -1) {
                eVar7 = eVar2;
                h(eVar, eVar7, sparseArray, i19, ConstraintAnchor$Type.BASELINE);
            } else {
                eVar7 = eVar2;
                int i20 = eVar7.n;
                if (i20 != -1) {
                    h(eVar, eVar7, sparseArray, i20, ConstraintAnchor$Type.TOP);
                } else {
                    int i21 = eVar7.o;
                    if (i21 != -1) {
                        h(eVar, eVar7, sparseArray, i21, ConstraintAnchor$Type.BOTTOM);
                        eVar8 = eVar;
                    }
                    if (f4 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        eVar8.f0 = f4;
                    }
                    f2 = eVar7.F;
                    if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        eVar8.g0 = f2;
                    }
                }
            }
            eVar8 = eVar;
            if (f4 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                eVar8.f0 = f4;
            }
            f2 = eVar7.F;
            if (f2 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                eVar8.g0 = f2;
            }
        }
        if (z && ((i3 = eVar7.T) != -1 || eVar7.U != -1)) {
            int i22 = eVar7.U;
            eVar8.a0 = i3;
            eVar8.b0 = i22;
        }
        if (eVar7.a0) {
            eVar8.O(ConstraintWidget$DimensionBehaviour.FIXED);
            eVar8.S(((ViewGroup.MarginLayoutParams) eVar7).width);
            if (((ViewGroup.MarginLayoutParams) eVar7).width == -2) {
                eVar8.O(ConstraintWidget$DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) eVar7).width == -1) {
            if (eVar7.W) {
                eVar8.O(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                eVar8.O(ConstraintWidget$DimensionBehaviour.MATCH_PARENT);
            }
            eVar8.k(ConstraintAnchor$Type.LEFT).f9169g = ((ViewGroup.MarginLayoutParams) eVar7).leftMargin;
            eVar8.k(ConstraintAnchor$Type.RIGHT).f9169g = ((ViewGroup.MarginLayoutParams) eVar7).rightMargin;
        } else {
            eVar8.O(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
            eVar8.S(0);
        }
        if (eVar7.b0) {
            eVar8.Q(ConstraintWidget$DimensionBehaviour.FIXED);
            eVar8.N(((ViewGroup.MarginLayoutParams) eVar7).height);
            if (((ViewGroup.MarginLayoutParams) eVar7).height == -2) {
                eVar8.Q(ConstraintWidget$DimensionBehaviour.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) eVar7).height == -1) {
            if (eVar7.X) {
                eVar8.Q(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
            } else {
                eVar8.Q(ConstraintWidget$DimensionBehaviour.MATCH_PARENT);
            }
            eVar8.k(ConstraintAnchor$Type.TOP).f9169g = ((ViewGroup.MarginLayoutParams) eVar7).topMargin;
            eVar8.k(ConstraintAnchor$Type.BOTTOM).f9169g = ((ViewGroup.MarginLayoutParams) eVar7).bottomMargin;
        } else {
            eVar8.Q(ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT);
            eVar8.N(0);
        }
        String str = eVar7.G;
        if (str == null || str.length() == 0) {
            eVar8.Y = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        } else {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                i2 = 0;
            } else {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase("W")) {
                    i4 = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i4 = 1;
                }
                i2 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i2);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    } else {
                        fAbs = 0.0f;
                    }
                } else {
                    String strSubstring3 = str.substring(i2, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                        fAbs = 0.0f;
                    } else {
                        float f6 = Float.parseFloat(strSubstring3);
                        float f7 = Float.parseFloat(strSubstring4);
                        if (f6 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f7 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fAbs = 0.0f;
                        } else {
                            fAbs = i4 == 1 ? Math.abs(f7 / f6) : Math.abs(f6 / f7);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
            if (fAbs > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                eVar8.Y = fAbs;
                eVar8.Z = i4;
            }
        }
        float f8 = eVar7.H;
        float[] fArr = eVar8.n0;
        fArr[0] = f8;
        fArr[1] = eVar7.I;
        eVar8.l0 = eVar7.J;
        eVar8.m0 = eVar7.K;
        int i23 = eVar7.Z;
        if (i23 >= 0 && i23 <= 3) {
            eVar8.r = i23;
        }
        eVar8.P(eVar7.R, eVar7.L, eVar7.N, eVar7.P);
        eVar8.R(eVar7.S, eVar7.M, eVar7.O, eVar7.Q);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<b> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.mConstraintHelpers.get(i2).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i4 = Integer.parseInt(strArrSplit[0]);
                        int i5 = Integer.parseInt(strArrSplit[1]);
                        int i6 = Integer.parseInt(strArrSplit[2]);
                        int i7 = (int) ((i4 / 1080.0f) * width);
                        int i8 = (int) ((i5 / 1920.0f) * height);
                        int i9 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f2 = i7;
                        float f3 = i8;
                        float f4 = i7 + ((int) ((i6 / 1080.0f) * width));
                        canvas.drawLine(f2, f3, f4, f3, paint);
                        float f5 = i8 + i9;
                        canvas.drawLine(f4, f3, f4, f5, paint);
                        canvas.drawLine(f4, f5, f2, f5, paint);
                        canvas.drawLine(f2, f5, f2, f3, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f2, f3, f4, f5, paint);
                        canvas.drawLine(f2, f5, f4, f3, paint);
                    }
                }
            }
        }
    }

    public boolean dynamicUpdateConstraints(int i2, int i3) {
        if (this.mModifiers != null) {
            View.MeasureSpec.getSize(i2);
            View.MeasureSpec.getSize(i3);
            Iterator<g> it = this.mModifiers.iterator();
            while (it.hasNext()) {
                if (it.next() != null) {
                    defpackage.e.c();
                    break;
                }
                Iterator it2 = this.mLayoutWidget.u0.iterator();
                if (it2.hasNext()) {
                    View view = (View) ((androidx.constraintlayout.core.widgets.e) it2.next()).h0;
                    view.getId();
                    throw null;
                }
            }
        }
        return false;
    }

    public void fillMetrics(androidx.constraintlayout.core.d dVar) {
        this.mLayoutWidget.A0.getClass();
    }

    @Override // android.view.View
    public void forceLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public e generateDefaultLayoutParams() {
        return new e(-2, -2);
    }

    @Override // android.view.ViewGroup
    public e generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        e eVar = new e(context, attributeSet);
        eVar.f9446a = -1;
        eVar.b = -1;
        eVar.f9447c = -1.0f;
        eVar.f9448d = true;
        eVar.f9449e = -1;
        eVar.f9450f = -1;
        eVar.f9451g = -1;
        eVar.f9452h = -1;
        eVar.f9453i = -1;
        eVar.f9454j = -1;
        eVar.f9455k = -1;
        eVar.f9456l = -1;
        eVar.f9457m = -1;
        eVar.n = -1;
        eVar.o = -1;
        eVar.p = -1;
        eVar.q = 0;
        eVar.r = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        eVar.s = -1;
        eVar.t = -1;
        eVar.u = -1;
        eVar.v = -1;
        eVar.w = Integer.MIN_VALUE;
        eVar.x = Integer.MIN_VALUE;
        eVar.y = Integer.MIN_VALUE;
        eVar.z = Integer.MIN_VALUE;
        eVar.A = Integer.MIN_VALUE;
        eVar.B = Integer.MIN_VALUE;
        eVar.C = Integer.MIN_VALUE;
        eVar.D = 0;
        eVar.E = 0.5f;
        eVar.F = 0.5f;
        eVar.G = null;
        eVar.H = -1.0f;
        eVar.I = -1.0f;
        eVar.J = 0;
        eVar.K = 0;
        eVar.L = 0;
        eVar.M = 0;
        eVar.N = 0;
        eVar.O = 0;
        eVar.P = 0;
        eVar.Q = 0;
        eVar.R = 1.0f;
        eVar.S = 1.0f;
        eVar.T = -1;
        eVar.U = -1;
        eVar.V = -1;
        eVar.W = false;
        eVar.X = false;
        eVar.Y = null;
        eVar.Z = 0;
        eVar.a0 = true;
        eVar.b0 = true;
        eVar.c0 = false;
        eVar.d0 = false;
        eVar.e0 = false;
        eVar.f0 = -1;
        eVar.g0 = -1;
        eVar.h0 = -1;
        eVar.i0 = -1;
        eVar.j0 = Integer.MIN_VALUE;
        eVar.k0 = Integer.MIN_VALUE;
        eVar.l0 = 0.5f;
        eVar.p0 = new androidx.constraintlayout.core.widgets.e();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, u.ConstraintLayout_Layout);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            int i3 = d.f9445a.get(index);
            switch (i3) {
                case 1:
                    eVar.V = typedArrayObtainStyledAttributes.getInt(index, eVar.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, eVar.p);
                    eVar.p = resourceId;
                    if (resourceId == -1) {
                        eVar.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    eVar.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.q);
                    break;
                case 4:
                    float f2 = typedArrayObtainStyledAttributes.getFloat(index, eVar.r) % 360.0f;
                    eVar.r = f2;
                    if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        eVar.r = (360.0f - f2) % 360.0f;
                    }
                    break;
                case 5:
                    eVar.f9446a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.f9446a);
                    break;
                case 6:
                    eVar.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.b);
                    break;
                case 7:
                    eVar.f9447c = typedArrayObtainStyledAttributes.getFloat(index, eVar.f9447c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f9449e);
                    eVar.f9449e = resourceId2;
                    if (resourceId2 == -1) {
                        eVar.f9449e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f9450f);
                    eVar.f9450f = resourceId3;
                    if (resourceId3 == -1) {
                        eVar.f9450f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f9451g);
                    eVar.f9451g = resourceId4;
                    if (resourceId4 == -1) {
                        eVar.f9451g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f9452h);
                    eVar.f9452h = resourceId5;
                    if (resourceId5 == -1) {
                        eVar.f9452h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f9453i);
                    eVar.f9453i = resourceId6;
                    if (resourceId6 == -1) {
                        eVar.f9453i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f9454j);
                    eVar.f9454j = resourceId7;
                    if (resourceId7 == -1) {
                        eVar.f9454j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f9455k);
                    eVar.f9455k = resourceId8;
                    if (resourceId8 == -1) {
                        eVar.f9455k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f9456l);
                    eVar.f9456l = resourceId9;
                    if (resourceId9 == -1) {
                        eVar.f9456l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.f9457m);
                    eVar.f9457m = resourceId10;
                    if (resourceId10 == -1) {
                        eVar.f9457m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.s);
                    eVar.s = resourceId11;
                    if (resourceId11 == -1) {
                        eVar.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.t);
                    eVar.t = resourceId12;
                    if (resourceId12 == -1) {
                        eVar.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.u);
                    eVar.u = resourceId13;
                    if (resourceId13 == -1) {
                        eVar.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.v);
                    eVar.v = resourceId14;
                    if (resourceId14 == -1) {
                        eVar.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    eVar.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.w);
                    break;
                case 22:
                    eVar.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.x);
                    break;
                case 23:
                    eVar.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.y);
                    break;
                case 24:
                    eVar.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.z);
                    break;
                case 25:
                    eVar.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.A);
                    break;
                case 26:
                    eVar.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.B);
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    eVar.W = typedArrayObtainStyledAttributes.getBoolean(index, eVar.W);
                    break;
                case 28:
                    eVar.X = typedArrayObtainStyledAttributes.getBoolean(index, eVar.X);
                    break;
                case 29:
                    eVar.E = typedArrayObtainStyledAttributes.getFloat(index, eVar.E);
                    break;
                case 30:
                    eVar.F = typedArrayObtainStyledAttributes.getFloat(index, eVar.F);
                    break;
                case 31:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    eVar.L = i4;
                    if (i4 == 1) {
                        Log.e(TAG, "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i5 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    eVar.M = i5;
                    if (i5 == 1) {
                        Log.e(TAG, "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        eVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.N) == -2) {
                            eVar.N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        eVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.P) == -2) {
                            eVar.P = -2;
                        }
                    }
                    break;
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                    eVar.R = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, typedArrayObtainStyledAttributes.getFloat(index, eVar.R));
                    eVar.L = 2;
                    break;
                case 36:
                    try {
                        eVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.O) == -2) {
                            eVar.O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        eVar.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, eVar.Q) == -2) {
                            eVar.Q = -2;
                        }
                    }
                    break;
                case 38:
                    eVar.S = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, typedArrayObtainStyledAttributes.getFloat(index, eVar.S));
                    eVar.M = 2;
                    break;
                default:
                    switch (i3) {
                        case 44:
                            q.t(eVar, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            eVar.H = typedArrayObtainStyledAttributes.getFloat(index, eVar.H);
                            break;
                        case 46:
                            eVar.I = typedArrayObtainStyledAttributes.getFloat(index, eVar.I);
                            break;
                        case 47:
                            eVar.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            eVar.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            eVar.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.T);
                            break;
                        case 50:
                            eVar.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, eVar.U);
                            break;
                        case 51:
                            eVar.Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.n);
                            eVar.n = resourceId15;
                            if (resourceId15 == -1) {
                                eVar.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, eVar.o);
                            eVar.o = resourceId16;
                            if (resourceId16 == -1) {
                                eVar.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            eVar.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.D);
                            break;
                        case 55:
                            eVar.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, eVar.C);
                            break;
                        default:
                            switch (i3) {
                                case 64:
                                    q.s(eVar, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    q.s(eVar, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    eVar.Z = typedArrayObtainStyledAttributes.getInt(index, eVar.Z);
                                    break;
                                case 67:
                                    eVar.f9448d = typedArrayObtainStyledAttributes.getBoolean(index, eVar.f9448d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        eVar.a();
        return eVar;
    }

    public Object getDesignInformation(int i2, Object obj) {
        if (i2 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.mDesignIds;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.H0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.mLayoutWidget.f9182k == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.mLayoutWidget.f9182k = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.mLayoutWidget.f9182k = "parent";
            }
        }
        androidx.constraintlayout.core.widgets.f fVar = this.mLayoutWidget;
        if (fVar.k0 == null) {
            fVar.k0 = fVar.f9182k;
            Log.v(TAG, " setDebugName " + this.mLayoutWidget.k0);
        }
        for (androidx.constraintlayout.core.widgets.e eVar : this.mLayoutWidget.u0) {
            View view = (View) eVar.h0;
            if (view != null) {
                if (eVar.f9182k == null && (id = view.getId()) != -1) {
                    eVar.f9182k = getContext().getResources().getResourceEntryName(id);
                }
                if (eVar.k0 == null) {
                    eVar.k0 = eVar.f9182k;
                    Log.v(TAG, " setDebugName " + eVar.k0);
                }
            }
        }
        this.mLayoutWidget.p(sb);
        return sb.toString();
    }

    public View getViewById(int i2) {
        return this.mChildrenByIds.get(i2);
    }

    public final androidx.constraintlayout.core.widgets.e getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof e) {
            return ((e) view.getLayoutParams()).p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof e) {
            return ((e) view.getLayoutParams()).p0;
        }
        return null;
    }

    public final void h(androidx.constraintlayout.core.widgets.e eVar, e eVar2, SparseArray sparseArray, int i2, ConstraintAnchor$Type constraintAnchor$Type) {
        View view = this.mChildrenByIds.get(i2);
        androidx.constraintlayout.core.widgets.e eVar3 = (androidx.constraintlayout.core.widgets.e) sparseArray.get(i2);
        if (eVar3 == null || view == null || !(view.getLayoutParams() instanceof e)) {
            return;
        }
        eVar2.c0 = true;
        ConstraintAnchor$Type constraintAnchor$Type2 = ConstraintAnchor$Type.BASELINE;
        if (constraintAnchor$Type == constraintAnchor$Type2) {
            e eVar4 = (e) view.getLayoutParams();
            eVar4.c0 = true;
            eVar4.p0.F = true;
        }
        eVar.k(constraintAnchor$Type2).b(eVar3.k(constraintAnchor$Type), eVar2.D, eVar2.C, true);
        eVar.F = true;
        eVar.k(ConstraintAnchor$Type.TOP).j();
        eVar.k(ConstraintAnchor$Type.BOTTOM).j();
    }

    public boolean isChecked() {
        return isSelected();
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void loadLayoutDescription(int i2) {
        if (i2 == 0) {
            this.mConstraintLayoutSpec = null;
            return;
        }
        try {
            this.mConstraintLayoutSpec = new j(getContext(), this, i2);
        } catch (Resources.NotFoundException unused) {
            this.mConstraintLayoutSpec = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            e eVar = (e) childAt.getLayoutParams();
            androidx.constraintlayout.core.widgets.e eVar2 = eVar.p0;
            if (childAt.getVisibility() != 8 || eVar.d0 || eVar.e0 || zIsInEditMode) {
                int iT = eVar2.t();
                int iU = eVar2.u();
                childAt.layout(iT, iU, eVar2.s() + iT, eVar2.m() + iU);
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                this.mConstraintHelpers.get(i7).l();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        boolean z;
        String str;
        int iG;
        androidx.constraintlayout.core.widgets.e eVar;
        boolean zDynamicUpdateConstraints = this.mDirtyHierarchy | dynamicUpdateConstraints(i2, i3);
        this.mDirtyHierarchy = zDynamicUpdateConstraints;
        if (!zDynamicUpdateConstraints) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                if (getChildAt(i4).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
            }
        }
        this.mOnMeasureWidthMeasureSpec = i2;
        this.mOnMeasureHeightMeasureSpec = i3;
        this.mLayoutWidget.z0 = isRtl();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            int childCount2 = getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (getChildAt(i5).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i5++;
                }
            }
            if (z) {
                boolean zIsInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i6 = 0; i6 < childCount3; i6++) {
                    androidx.constraintlayout.core.widgets.e viewWidget = getViewWidget(getChildAt(i6));
                    if (viewWidget != null) {
                        viewWidget.E();
                    }
                }
                if (zIsInEditMode) {
                    for (int i7 = 0; i7 < childCount3; i7++) {
                        View childAt = getChildAt(i7);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int iIndexOf = resourceName.indexOf(47);
                            if (iIndexOf != -1) {
                                resourceName = resourceName.substring(iIndexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id == 0) {
                                eVar = this.mLayoutWidget;
                            } else {
                                View viewFindViewById = this.mChildrenByIds.get(id);
                                if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                                    onViewAdded(viewFindViewById);
                                }
                                eVar = viewFindViewById == this ? this.mLayoutWidget : viewFindViewById == null ? null : ((e) viewFindViewById.getLayoutParams()).p0;
                            }
                            eVar.k0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.mConstraintSetId != -1) {
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        getChildAt(i8).getId();
                    }
                }
                q qVar = this.mConstraintSet;
                if (qVar != null) {
                    qVar.c(this);
                }
                this.mLayoutWidget.u0.clear();
                int size = this.mConstraintHelpers.size();
                if (size > 0) {
                    for (int i9 = 0; i9 < size; i9++) {
                        b bVar = this.mConstraintHelpers.get(i9);
                        HashMap map = bVar.f9443g;
                        if (bVar.isInEditMode()) {
                            bVar.setIds(bVar.f9441e);
                        }
                        androidx.constraintlayout.core.widgets.k kVar = bVar.f9440d;
                        if (kVar != null) {
                            kVar.v0 = 0;
                            Arrays.fill(kVar.u0, (Object) null);
                            for (int i10 = 0; i10 < bVar.b; i10++) {
                                int i11 = bVar.f9438a[i10];
                                View viewById = getViewById(i11);
                                if (viewById == null && (iG = bVar.g(this, (str = (String) map.get(Integer.valueOf(i11))))) != 0) {
                                    bVar.f9438a[i10] = iG;
                                    map.put(Integer.valueOf(iG), str);
                                    viewById = getViewById(iG);
                                }
                                if (viewById != null) {
                                    bVar.f9440d.V(getViewWidget(viewById));
                                }
                            }
                            bVar.f9440d.X();
                        }
                    }
                }
                for (int i12 = 0; i12 < childCount3; i12++) {
                    getChildAt(i12);
                }
                this.mTempMapIdToWidget.clear();
                this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
                this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
                for (int i13 = 0; i13 < childCount3; i13++) {
                    View childAt2 = getChildAt(i13);
                    this.mTempMapIdToWidget.put(childAt2.getId(), getViewWidget(childAt2));
                }
                for (int i14 = 0; i14 < childCount3; i14++) {
                    View childAt3 = getChildAt(i14);
                    androidx.constraintlayout.core.widgets.e viewWidget2 = getViewWidget(childAt3);
                    if (viewWidget2 != null) {
                        e eVar2 = (e) childAt3.getLayoutParams();
                        this.mLayoutWidget.V(viewWidget2);
                        applyConstraintsFromLayoutParams(zIsInEditMode, childAt3, viewWidget2, eVar2, this.mTempMapIdToWidget);
                    }
                }
            }
            if (z) {
                androidx.constraintlayout.core.widgets.f fVar = this.mLayoutWidget;
                fVar.v0.o(fVar);
            }
        }
        this.mLayoutWidget.A0.getClass();
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i2, i3);
        int iS = this.mLayoutWidget.s();
        int iM = this.mLayoutWidget.m();
        androidx.constraintlayout.core.widgets.f fVar2 = this.mLayoutWidget;
        resolveMeasuredDimension(i2, i3, iS, iM, fVar2.I0, fVar2.J0);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        androidx.constraintlayout.core.widgets.e viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof androidx.constraintlayout.core.widgets.j)) {
            e eVar = (e) view.getLayoutParams();
            androidx.constraintlayout.core.widgets.j jVar = new androidx.constraintlayout.core.widgets.j();
            eVar.p0 = jVar;
            eVar.d0 = true;
            jVar.W(eVar.V);
        }
        if (view instanceof b) {
            b bVar = (b) view;
            bVar.m();
            ((e) view.getLayoutParams()).e0 = true;
            if (!this.mConstraintHelpers.contains(bVar)) {
                this.mConstraintHelpers.add(bVar);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        androidx.constraintlayout.core.widgets.e viewWidget = getViewWidget(view);
        this.mLayoutWidget.u0.remove(viewWidget);
        viewWidget.E();
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int i2) {
        this.mConstraintLayoutSpec = new j(getContext(), this, i2);
    }

    public void removeValueModifier(g gVar) {
        if (gVar == null) {
            return;
        }
        this.mModifiers.remove(gVar);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        f fVar = this.mMeasurer;
        int i6 = fVar.f9461e;
        int iResolveSizeAndState = View.resolveSizeAndState(i4 + fVar.f9460d, i2, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i5 + i6, i3, 0) & 16777215;
        int iMin = Math.min(this.mMaxWidth, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.mMaxHeight, iResolveSizeAndState2);
        if (z) {
            iMin |= 16777216;
        }
        if (z2) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.mLastMeasureWidth = iMin;
        this.mLastMeasureHeight = iMin2;
    }

    public void resolveSystem(androidx.constraintlayout.core.widgets.f fVar, int i2, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size2 = View.MeasureSpec.getSize(i4);
        int iMax = Math.max(0, getPaddingTop());
        int iMax2 = Math.max(0, getPaddingBottom());
        int i5 = iMax + iMax2;
        int paddingWidth = getPaddingWidth();
        f fVar2 = this.mMeasurer;
        fVar2.b = iMax;
        fVar2.f9459c = iMax2;
        fVar2.f9460d = paddingWidth;
        fVar2.f9461e = i5;
        fVar2.f9462f = i3;
        fVar2.f9463g = i4;
        int iMax3 = Math.max(0, getPaddingStart());
        int iMax4 = Math.max(0, getPaddingEnd());
        if (iMax3 <= 0 && iMax4 <= 0) {
            iMax3 = Math.max(0, getPaddingLeft());
        } else if (isRtl()) {
            iMax3 = iMax4;
        }
        int i6 = size - paddingWidth;
        int i7 = size2 - i5;
        setSelfDimensionBehaviour(fVar, mode, i6, mode2, i7);
        fVar.a0(i2, mode, i6, mode2, i7, iMax3, iMax);
    }

    public void setConstraintSet(q qVar) {
        this.mConstraintSet = qVar;
    }

    public void setDesignInformation(int i2, Object obj, Object obj2) {
        if (i2 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf(RemoteSettings.FORWARD_SLASH_STRING);
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.mDesignIds.put(strSubstring, (Integer) obj2);
        }
    }

    @Override // android.view.View
    public void setId(int i2) {
        this.mChildrenByIds.remove(getId());
        super.setId(i2);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i2) {
        if (i2 == this.mMaxHeight) {
            return;
        }
        this.mMaxHeight = i2;
        requestLayout();
    }

    public void setMaxWidth(int i2) {
        if (i2 == this.mMaxWidth) {
            return;
        }
        this.mMaxWidth = i2;
        requestLayout();
    }

    public void setMinHeight(int i2) {
        if (i2 == this.mMinHeight) {
            return;
        }
        this.mMinHeight = i2;
        requestLayout();
    }

    public void setMinWidth(int i2) {
        if (i2 == this.mMinWidth) {
            return;
        }
        this.mMinWidth = i2;
        requestLayout();
    }

    public void setOnConstraintsChanged(s sVar) {
        j jVar = this.mConstraintLayoutSpec;
        if (jVar != null) {
            jVar.getClass();
        }
    }

    public void setOptimizationLevel(int i2) {
        this.mOptimizationLevel = i2;
        androidx.constraintlayout.core.widgets.f fVar = this.mLayoutWidget;
        fVar.H0 = i2;
        androidx.constraintlayout.core.c.q = fVar.c0(512);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r2
  0x003e: PHI (r2v4 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour) = 
  (r2v3 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
  (r2v0 androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour)
 binds: [B:21:0x004a, B:17:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    public void setSelfDimensionBehaviour(androidx.constraintlayout.core.widgets.f fVar, int i2, int i3, int i4, int i5) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        f fVar2 = this.mMeasurer;
        int i6 = fVar2.f9461e;
        int i7 = fVar2.f9460d;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.FIXED;
        int childCount = getChildCount();
        if (i2 == Integer.MIN_VALUE) {
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i3 = Math.max(0, this.mMinWidth);
            }
        } else if (i2 == 0) {
            constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            i3 = childCount == 0 ? Math.max(0, this.mMinWidth) : 0;
        } else if (i2 != 1073741824) {
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
        } else {
            i3 = Math.min(this.mMaxWidth - i7, i3);
            constraintWidget$DimensionBehaviour = constraintWidget$DimensionBehaviour2;
        }
        if (i4 == Integer.MIN_VALUE) {
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i5 = Math.max(0, this.mMinHeight);
            }
        } else if (i4 == 0) {
            constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
            if (childCount == 0) {
                i5 = Math.max(0, this.mMinHeight);
            } else {
                i5 = 0;
            }
        } else if (i4 != 1073741824) {
            i5 = 0;
        } else {
            i5 = Math.min(this.mMaxHeight - i6, i5);
        }
        if (i3 != fVar.s() || i5 != fVar.m()) {
            fVar.w0.f9112c = true;
        }
        fVar.a0 = 0;
        fVar.b0 = 0;
        int i8 = this.mMaxWidth - i7;
        int[] iArr = fVar.D;
        iArr[0] = i8;
        iArr[1] = this.mMaxHeight - i6;
        fVar.d0 = 0;
        fVar.e0 = 0;
        fVar.O(constraintWidget$DimensionBehaviour);
        fVar.S(i3);
        fVar.Q(constraintWidget$DimensionBehaviour2);
        fVar.N(i5);
        int i9 = this.mMinWidth - i7;
        if (i9 < 0) {
            fVar.d0 = 0;
        } else {
            fVar.d0 = i9;
        }
        int i10 = this.mMinHeight - i6;
        if (i10 < 0) {
            fVar.e0 = 0;
        } else {
            fVar.e0 = i10;
        }
    }

    public void setState(int i2, int i3, int i4) {
        j jVar = this.mConstraintLayoutSpec;
        if (jVar != null) {
            jVar.b(i3, i4, i2);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.core.widgets.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new f(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        a(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.core.widgets.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new f(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        a(attributeSet, i2, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new androidx.constraintlayout.core.widgets.f();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new f(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        a(attributeSet, i2, i3);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        e eVar = new e(layoutParams);
        eVar.f9446a = -1;
        eVar.b = -1;
        eVar.f9447c = -1.0f;
        eVar.f9448d = true;
        eVar.f9449e = -1;
        eVar.f9450f = -1;
        eVar.f9451g = -1;
        eVar.f9452h = -1;
        eVar.f9453i = -1;
        eVar.f9454j = -1;
        eVar.f9455k = -1;
        eVar.f9456l = -1;
        eVar.f9457m = -1;
        eVar.n = -1;
        eVar.o = -1;
        eVar.p = -1;
        eVar.q = 0;
        eVar.r = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        eVar.s = -1;
        eVar.t = -1;
        eVar.u = -1;
        eVar.v = -1;
        eVar.w = Integer.MIN_VALUE;
        eVar.x = Integer.MIN_VALUE;
        eVar.y = Integer.MIN_VALUE;
        eVar.z = Integer.MIN_VALUE;
        eVar.A = Integer.MIN_VALUE;
        eVar.B = Integer.MIN_VALUE;
        eVar.C = Integer.MIN_VALUE;
        eVar.D = 0;
        eVar.E = 0.5f;
        eVar.F = 0.5f;
        eVar.G = null;
        eVar.H = -1.0f;
        eVar.I = -1.0f;
        eVar.J = 0;
        eVar.K = 0;
        eVar.L = 0;
        eVar.M = 0;
        eVar.N = 0;
        eVar.O = 0;
        eVar.P = 0;
        eVar.Q = 0;
        eVar.R = 1.0f;
        eVar.S = 1.0f;
        eVar.T = -1;
        eVar.U = -1;
        eVar.V = -1;
        eVar.W = false;
        eVar.X = false;
        eVar.Y = null;
        eVar.Z = 0;
        eVar.a0 = true;
        eVar.b0 = true;
        eVar.c0 = false;
        eVar.d0 = false;
        eVar.e0 = false;
        eVar.f0 = -1;
        eVar.g0 = -1;
        eVar.h0 = -1;
        eVar.i0 = -1;
        eVar.j0 = Integer.MIN_VALUE;
        eVar.k0 = Integer.MIN_VALUE;
        eVar.l0 = 0.5f;
        eVar.p0 = new androidx.constraintlayout.core.widgets.e();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = marginLayoutParams.bottomMargin;
            eVar.setMarginStart(marginLayoutParams.getMarginStart());
            eVar.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof e)) {
            return eVar;
        }
        e eVar2 = (e) layoutParams;
        eVar.f9446a = eVar2.f9446a;
        eVar.b = eVar2.b;
        eVar.f9447c = eVar2.f9447c;
        eVar.f9448d = eVar2.f9448d;
        eVar.f9449e = eVar2.f9449e;
        eVar.f9450f = eVar2.f9450f;
        eVar.f9451g = eVar2.f9451g;
        eVar.f9452h = eVar2.f9452h;
        eVar.f9453i = eVar2.f9453i;
        eVar.f9454j = eVar2.f9454j;
        eVar.f9455k = eVar2.f9455k;
        eVar.f9456l = eVar2.f9456l;
        eVar.f9457m = eVar2.f9457m;
        eVar.n = eVar2.n;
        eVar.o = eVar2.o;
        eVar.p = eVar2.p;
        eVar.q = eVar2.q;
        eVar.r = eVar2.r;
        eVar.s = eVar2.s;
        eVar.t = eVar2.t;
        eVar.u = eVar2.u;
        eVar.v = eVar2.v;
        eVar.w = eVar2.w;
        eVar.x = eVar2.x;
        eVar.y = eVar2.y;
        eVar.z = eVar2.z;
        eVar.A = eVar2.A;
        eVar.B = eVar2.B;
        eVar.C = eVar2.C;
        eVar.D = eVar2.D;
        eVar.E = eVar2.E;
        eVar.F = eVar2.F;
        eVar.G = eVar2.G;
        eVar.H = eVar2.H;
        eVar.I = eVar2.I;
        eVar.J = eVar2.J;
        eVar.K = eVar2.K;
        eVar.W = eVar2.W;
        eVar.X = eVar2.X;
        eVar.L = eVar2.L;
        eVar.M = eVar2.M;
        eVar.N = eVar2.N;
        eVar.P = eVar2.P;
        eVar.O = eVar2.O;
        eVar.Q = eVar2.Q;
        eVar.R = eVar2.R;
        eVar.S = eVar2.S;
        eVar.T = eVar2.T;
        eVar.U = eVar2.U;
        eVar.V = eVar2.V;
        eVar.a0 = eVar2.a0;
        eVar.b0 = eVar2.b0;
        eVar.c0 = eVar2.c0;
        eVar.d0 = eVar2.d0;
        eVar.f0 = eVar2.f0;
        eVar.g0 = eVar2.g0;
        eVar.h0 = eVar2.h0;
        eVar.i0 = eVar2.i0;
        eVar.j0 = eVar2.j0;
        eVar.k0 = eVar2.k0;
        eVar.l0 = eVar2.l0;
        eVar.Y = eVar2.Y;
        eVar.Z = eVar2.Z;
        eVar.p0 = eVar2.p0;
        return eVar;
    }
}
