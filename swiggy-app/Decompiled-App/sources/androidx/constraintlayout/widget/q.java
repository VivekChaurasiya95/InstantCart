package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.appsflyer.attribution.RequestError;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f9535h = {0, 4, 8};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final SparseIntArray f9536i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SparseIntArray f9537j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9538a;
    public String b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f9539c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9540d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f9541e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f9542f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f9543g = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f9536i = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f9537j = sparseIntArray2;
        sparseIntArray.append(u.Constraint_layout_constraintLeft_toLeftOf, 25);
        sparseIntArray.append(u.Constraint_layout_constraintLeft_toRightOf, 26);
        sparseIntArray.append(u.Constraint_layout_constraintRight_toLeftOf, 29);
        sparseIntArray.append(u.Constraint_layout_constraintRight_toRightOf, 30);
        sparseIntArray.append(u.Constraint_layout_constraintTop_toTopOf, 36);
        sparseIntArray.append(u.Constraint_layout_constraintTop_toBottomOf, 35);
        sparseIntArray.append(u.Constraint_layout_constraintBottom_toTopOf, 4);
        sparseIntArray.append(u.Constraint_layout_constraintBottom_toBottomOf, 3);
        sparseIntArray.append(u.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        sparseIntArray.append(u.Constraint_layout_constraintBaseline_toTopOf, 91);
        sparseIntArray.append(u.Constraint_layout_constraintBaseline_toBottomOf, 92);
        sparseIntArray.append(u.Constraint_layout_editor_absoluteX, 6);
        sparseIntArray.append(u.Constraint_layout_editor_absoluteY, 7);
        sparseIntArray.append(u.Constraint_layout_constraintGuide_begin, 17);
        sparseIntArray.append(u.Constraint_layout_constraintGuide_end, 18);
        sparseIntArray.append(u.Constraint_layout_constraintGuide_percent, 19);
        sparseIntArray.append(u.Constraint_guidelineUseRtl, 99);
        sparseIntArray.append(u.Constraint_android_orientation, 27);
        sparseIntArray.append(u.Constraint_layout_constraintStart_toEndOf, 32);
        sparseIntArray.append(u.Constraint_layout_constraintStart_toStartOf, 33);
        sparseIntArray.append(u.Constraint_layout_constraintEnd_toStartOf, 10);
        sparseIntArray.append(u.Constraint_layout_constraintEnd_toEndOf, 9);
        sparseIntArray.append(u.Constraint_layout_goneMarginLeft, 13);
        sparseIntArray.append(u.Constraint_layout_goneMarginTop, 16);
        sparseIntArray.append(u.Constraint_layout_goneMarginRight, 14);
        sparseIntArray.append(u.Constraint_layout_goneMarginBottom, 11);
        sparseIntArray.append(u.Constraint_layout_goneMarginStart, 15);
        sparseIntArray.append(u.Constraint_layout_goneMarginEnd, 12);
        sparseIntArray.append(u.Constraint_layout_constraintVertical_weight, 40);
        sparseIntArray.append(u.Constraint_layout_constraintHorizontal_weight, 39);
        sparseIntArray.append(u.Constraint_layout_constraintHorizontal_chainStyle, 41);
        sparseIntArray.append(u.Constraint_layout_constraintVertical_chainStyle, 42);
        sparseIntArray.append(u.Constraint_layout_constraintHorizontal_bias, 20);
        sparseIntArray.append(u.Constraint_layout_constraintVertical_bias, 37);
        sparseIntArray.append(u.Constraint_layout_constraintDimensionRatio, 5);
        sparseIntArray.append(u.Constraint_layout_constraintLeft_creator, 87);
        sparseIntArray.append(u.Constraint_layout_constraintTop_creator, 87);
        sparseIntArray.append(u.Constraint_layout_constraintRight_creator, 87);
        sparseIntArray.append(u.Constraint_layout_constraintBottom_creator, 87);
        sparseIntArray.append(u.Constraint_layout_constraintBaseline_creator, 87);
        sparseIntArray.append(u.Constraint_android_layout_marginLeft, 24);
        sparseIntArray.append(u.Constraint_android_layout_marginRight, 28);
        sparseIntArray.append(u.Constraint_android_layout_marginStart, 31);
        sparseIntArray.append(u.Constraint_android_layout_marginEnd, 8);
        sparseIntArray.append(u.Constraint_android_layout_marginTop, 34);
        sparseIntArray.append(u.Constraint_android_layout_marginBottom, 2);
        sparseIntArray.append(u.Constraint_android_layout_width, 23);
        sparseIntArray.append(u.Constraint_android_layout_height, 21);
        sparseIntArray.append(u.Constraint_layout_constraintWidth, 95);
        sparseIntArray.append(u.Constraint_layout_constraintHeight, 96);
        sparseIntArray.append(u.Constraint_android_visibility, 22);
        sparseIntArray.append(u.Constraint_android_alpha, 43);
        sparseIntArray.append(u.Constraint_android_elevation, 44);
        sparseIntArray.append(u.Constraint_android_rotationX, 45);
        sparseIntArray.append(u.Constraint_android_rotationY, 46);
        sparseIntArray.append(u.Constraint_android_rotation, 60);
        sparseIntArray.append(u.Constraint_android_scaleX, 47);
        sparseIntArray.append(u.Constraint_android_scaleY, 48);
        sparseIntArray.append(u.Constraint_android_transformPivotX, 49);
        sparseIntArray.append(u.Constraint_android_transformPivotY, 50);
        sparseIntArray.append(u.Constraint_android_translationX, 51);
        sparseIntArray.append(u.Constraint_android_translationY, 52);
        sparseIntArray.append(u.Constraint_android_translationZ, 53);
        sparseIntArray.append(u.Constraint_layout_constraintWidth_default, 54);
        sparseIntArray.append(u.Constraint_layout_constraintHeight_default, 55);
        sparseIntArray.append(u.Constraint_layout_constraintWidth_max, 56);
        sparseIntArray.append(u.Constraint_layout_constraintHeight_max, 57);
        sparseIntArray.append(u.Constraint_layout_constraintWidth_min, 58);
        sparseIntArray.append(u.Constraint_layout_constraintHeight_min, 59);
        sparseIntArray.append(u.Constraint_layout_constraintCircle, 61);
        sparseIntArray.append(u.Constraint_layout_constraintCircleRadius, 62);
        sparseIntArray.append(u.Constraint_layout_constraintCircleAngle, 63);
        sparseIntArray.append(u.Constraint_animateRelativeTo, 64);
        sparseIntArray.append(u.Constraint_transitionEasing, 65);
        sparseIntArray.append(u.Constraint_drawPath, 66);
        sparseIntArray.append(u.Constraint_transitionPathRotate, 67);
        sparseIntArray.append(u.Constraint_motionStagger, 79);
        sparseIntArray.append(u.Constraint_android_id, 38);
        sparseIntArray.append(u.Constraint_motionProgress, 68);
        sparseIntArray.append(u.Constraint_layout_constraintWidth_percent, 69);
        sparseIntArray.append(u.Constraint_layout_constraintHeight_percent, 70);
        sparseIntArray.append(u.Constraint_layout_wrapBehaviorInParent, 97);
        sparseIntArray.append(u.Constraint_chainUseRtl, 71);
        sparseIntArray.append(u.Constraint_barrierDirection, 72);
        sparseIntArray.append(u.Constraint_barrierMargin, 73);
        sparseIntArray.append(u.Constraint_constraint_referenced_ids, 74);
        sparseIntArray.append(u.Constraint_barrierAllowsGoneWidgets, 75);
        sparseIntArray.append(u.Constraint_pathMotionArc, 76);
        sparseIntArray.append(u.Constraint_layout_constraintTag, 77);
        sparseIntArray.append(u.Constraint_visibilityMode, 78);
        sparseIntArray.append(u.Constraint_layout_constrainedWidth, 80);
        sparseIntArray.append(u.Constraint_layout_constrainedHeight, 81);
        sparseIntArray.append(u.Constraint_polarRelativeTo, 82);
        sparseIntArray.append(u.Constraint_transformPivotTarget, 83);
        sparseIntArray.append(u.Constraint_quantizeMotionSteps, 84);
        sparseIntArray.append(u.Constraint_quantizeMotionPhase, 85);
        sparseIntArray.append(u.Constraint_quantizeMotionInterpolator, 86);
        sparseIntArray2.append(u.ConstraintOverride_layout_editor_absoluteY, 6);
        sparseIntArray2.append(u.ConstraintOverride_layout_editor_absoluteY, 7);
        sparseIntArray2.append(u.ConstraintOverride_android_orientation, 27);
        sparseIntArray2.append(u.ConstraintOverride_layout_goneMarginLeft, 13);
        sparseIntArray2.append(u.ConstraintOverride_layout_goneMarginTop, 16);
        sparseIntArray2.append(u.ConstraintOverride_layout_goneMarginRight, 14);
        sparseIntArray2.append(u.ConstraintOverride_layout_goneMarginBottom, 11);
        sparseIntArray2.append(u.ConstraintOverride_layout_goneMarginStart, 15);
        sparseIntArray2.append(u.ConstraintOverride_layout_goneMarginEnd, 12);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintVertical_weight, 40);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintVertical_bias, 37);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintDimensionRatio, 5);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintLeft_creator, 87);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintTop_creator, 87);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintRight_creator, 87);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintBottom_creator, 87);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintBaseline_creator, 87);
        sparseIntArray2.append(u.ConstraintOverride_android_layout_marginLeft, 24);
        sparseIntArray2.append(u.ConstraintOverride_android_layout_marginRight, 28);
        sparseIntArray2.append(u.ConstraintOverride_android_layout_marginStart, 31);
        sparseIntArray2.append(u.ConstraintOverride_android_layout_marginEnd, 8);
        sparseIntArray2.append(u.ConstraintOverride_android_layout_marginTop, 34);
        sparseIntArray2.append(u.ConstraintOverride_android_layout_marginBottom, 2);
        sparseIntArray2.append(u.ConstraintOverride_android_layout_width, 23);
        sparseIntArray2.append(u.ConstraintOverride_android_layout_height, 21);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintWidth, 95);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintHeight, 96);
        sparseIntArray2.append(u.ConstraintOverride_android_visibility, 22);
        sparseIntArray2.append(u.ConstraintOverride_android_alpha, 43);
        sparseIntArray2.append(u.ConstraintOverride_android_elevation, 44);
        sparseIntArray2.append(u.ConstraintOverride_android_rotationX, 45);
        sparseIntArray2.append(u.ConstraintOverride_android_rotationY, 46);
        sparseIntArray2.append(u.ConstraintOverride_android_rotation, 60);
        sparseIntArray2.append(u.ConstraintOverride_android_scaleX, 47);
        sparseIntArray2.append(u.ConstraintOverride_android_scaleY, 48);
        sparseIntArray2.append(u.ConstraintOverride_android_transformPivotX, 49);
        sparseIntArray2.append(u.ConstraintOverride_android_transformPivotY, 50);
        sparseIntArray2.append(u.ConstraintOverride_android_translationX, 51);
        sparseIntArray2.append(u.ConstraintOverride_android_translationY, 52);
        sparseIntArray2.append(u.ConstraintOverride_android_translationZ, 53);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintWidth_default, 54);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintHeight_default, 55);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintWidth_max, 56);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintHeight_max, 57);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintWidth_min, 58);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintHeight_min, 59);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintCircleRadius, 62);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintCircleAngle, 63);
        sparseIntArray2.append(u.ConstraintOverride_animateRelativeTo, 64);
        sparseIntArray2.append(u.ConstraintOverride_transitionEasing, 65);
        sparseIntArray2.append(u.ConstraintOverride_drawPath, 66);
        sparseIntArray2.append(u.ConstraintOverride_transitionPathRotate, 67);
        sparseIntArray2.append(u.ConstraintOverride_motionStagger, 79);
        sparseIntArray2.append(u.ConstraintOverride_android_id, 38);
        sparseIntArray2.append(u.ConstraintOverride_motionTarget, 98);
        sparseIntArray2.append(u.ConstraintOverride_motionProgress, 68);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintWidth_percent, 69);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintHeight_percent, 70);
        sparseIntArray2.append(u.ConstraintOverride_chainUseRtl, 71);
        sparseIntArray2.append(u.ConstraintOverride_barrierDirection, 72);
        sparseIntArray2.append(u.ConstraintOverride_barrierMargin, 73);
        sparseIntArray2.append(u.ConstraintOverride_constraint_referenced_ids, 74);
        sparseIntArray2.append(u.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        sparseIntArray2.append(u.ConstraintOverride_pathMotionArc, 76);
        sparseIntArray2.append(u.ConstraintOverride_layout_constraintTag, 77);
        sparseIntArray2.append(u.ConstraintOverride_visibilityMode, 78);
        sparseIntArray2.append(u.ConstraintOverride_layout_constrainedWidth, 80);
        sparseIntArray2.append(u.ConstraintOverride_layout_constrainedHeight, 81);
        sparseIntArray2.append(u.ConstraintOverride_polarRelativeTo, 82);
        sparseIntArray2.append(u.ConstraintOverride_transformPivotTarget, 83);
        sparseIntArray2.append(u.ConstraintOverride_quantizeMotionSteps, 84);
        sparseIntArray2.append(u.ConstraintOverride_quantizeMotionPhase, 85);
        sparseIntArray2.append(u.ConstraintOverride_quantizeMotionInterpolator, 86);
        sparseIntArray2.append(u.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    public static l d(Context context, XmlResourceParser xmlResourceParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        l lVar = new l();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, u.ConstraintOverride);
        u(lVar, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return lVar;
    }

    public static int[] l(Barrier barrier, String str) {
        int iIntValue;
        Object designInformation;
        String[] strArrSplit = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i2 = 0;
        int i3 = 0;
        while (i2 < strArrSplit.length) {
            String strTrim = strArrSplit[i2].trim();
            try {
                iIntValue = t.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout) && (designInformation = ((ConstraintLayout) barrier.getParent()).getDesignInformation(0, strTrim)) != null && (designInformation instanceof Integer)) {
                iIntValue = ((Integer) designInformation).intValue();
            }
            iArr[i3] = iIntValue;
            i2++;
            i3++;
        }
        return i3 != strArrSplit.length ? Arrays.copyOf(iArr, i3) : iArr;
    }

    public static l m(Context context, AttributeSet attributeSet, boolean z) {
        l lVar = new l();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? u.ConstraintOverride : u.Constraint);
        if (z) {
            u(lVar, typedArrayObtainStyledAttributes);
        } else {
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            int i2 = 0;
            while (true) {
                m mVar = lVar.f9491e;
                if (i2 < indexCount) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i2);
                    int i3 = u.Constraint_android_id;
                    o oVar = lVar.f9489c;
                    p pVar = lVar.f9492f;
                    n nVar = lVar.f9490d;
                    if (index != i3 && u.Constraint_android_layout_marginStart != index && u.Constraint_android_layout_marginEnd != index) {
                        nVar.f9507a = true;
                        mVar.b = true;
                        oVar.f9519a = true;
                        pVar.f9523a = true;
                    }
                    SparseIntArray sparseIntArray = f9536i;
                    switch (sparseIntArray.get(index)) {
                        case 1:
                            mVar.q = r(typedArrayObtainStyledAttributes, index, mVar.q);
                            break;
                        case 2:
                            mVar.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.J);
                            break;
                        case 3:
                            mVar.p = r(typedArrayObtainStyledAttributes, index, mVar.p);
                            break;
                        case 4:
                            mVar.o = r(typedArrayObtainStyledAttributes, index, mVar.o);
                            break;
                        case 5:
                            mVar.z = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            mVar.D = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, mVar.D);
                            break;
                        case 7:
                            mVar.E = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, mVar.E);
                            break;
                        case 8:
                            mVar.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.K);
                            break;
                        case 9:
                            mVar.w = r(typedArrayObtainStyledAttributes, index, mVar.w);
                            break;
                        case 10:
                            mVar.v = r(typedArrayObtainStyledAttributes, index, mVar.v);
                            break;
                        case 11:
                            mVar.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.Q);
                            break;
                        case 12:
                            mVar.R = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.R);
                            break;
                        case 13:
                            mVar.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.N);
                            break;
                        case 14:
                            mVar.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.P);
                            break;
                        case 15:
                            mVar.S = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.S);
                            break;
                        case 16:
                            mVar.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.O);
                            break;
                        case 17:
                            mVar.f9498e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, mVar.f9498e);
                            break;
                        case 18:
                            mVar.f9499f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, mVar.f9499f);
                            break;
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                            mVar.f9500g = typedArrayObtainStyledAttributes.getFloat(index, mVar.f9500g);
                            break;
                        case 20:
                            mVar.x = typedArrayObtainStyledAttributes.getFloat(index, mVar.x);
                            break;
                        case 21:
                            mVar.f9497d = typedArrayObtainStyledAttributes.getLayoutDimension(index, mVar.f9497d);
                            break;
                        case 22:
                            int i4 = typedArrayObtainStyledAttributes.getInt(index, oVar.b);
                            oVar.b = i4;
                            oVar.b = f9535h[i4];
                            break;
                        case 23:
                            mVar.f9496c = typedArrayObtainStyledAttributes.getLayoutDimension(index, mVar.f9496c);
                            break;
                        case 24:
                            mVar.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.G);
                            break;
                        case 25:
                            mVar.f9502i = r(typedArrayObtainStyledAttributes, index, mVar.f9502i);
                            break;
                        case 26:
                            mVar.f9503j = r(typedArrayObtainStyledAttributes, index, mVar.f9503j);
                            break;
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                            mVar.F = typedArrayObtainStyledAttributes.getInt(index, mVar.F);
                            break;
                        case 28:
                            mVar.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.H);
                            break;
                        case 29:
                            mVar.f9504k = r(typedArrayObtainStyledAttributes, index, mVar.f9504k);
                            break;
                        case 30:
                            mVar.f9505l = r(typedArrayObtainStyledAttributes, index, mVar.f9505l);
                            break;
                        case 31:
                            mVar.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.L);
                            break;
                        case 32:
                            mVar.t = r(typedArrayObtainStyledAttributes, index, mVar.t);
                            break;
                        case 33:
                            mVar.u = r(typedArrayObtainStyledAttributes, index, mVar.u);
                            break;
                        case 34:
                            mVar.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.I);
                            break;
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                            mVar.n = r(typedArrayObtainStyledAttributes, index, mVar.n);
                            break;
                        case 36:
                            mVar.f9506m = r(typedArrayObtainStyledAttributes, index, mVar.f9506m);
                            break;
                        case 37:
                            mVar.y = typedArrayObtainStyledAttributes.getFloat(index, mVar.y);
                            break;
                        case 38:
                            lVar.f9488a = typedArrayObtainStyledAttributes.getResourceId(index, lVar.f9488a);
                            break;
                        case 39:
                            mVar.V = typedArrayObtainStyledAttributes.getFloat(index, mVar.V);
                            break;
                        case 40:
                            mVar.U = typedArrayObtainStyledAttributes.getFloat(index, mVar.U);
                            break;
                        case RequestError.NO_DEV_KEY /* 41 */:
                            mVar.W = typedArrayObtainStyledAttributes.getInt(index, mVar.W);
                            break;
                        case 42:
                            mVar.X = typedArrayObtainStyledAttributes.getInt(index, mVar.X);
                            break;
                        case 43:
                            oVar.f9521d = typedArrayObtainStyledAttributes.getFloat(index, oVar.f9521d);
                            break;
                        case 44:
                            pVar.f9534m = true;
                            pVar.n = typedArrayObtainStyledAttributes.getDimension(index, pVar.n);
                            break;
                        case 45:
                            pVar.f9524c = typedArrayObtainStyledAttributes.getFloat(index, pVar.f9524c);
                            break;
                        case 46:
                            pVar.f9525d = typedArrayObtainStyledAttributes.getFloat(index, pVar.f9525d);
                            break;
                        case 47:
                            pVar.f9526e = typedArrayObtainStyledAttributes.getFloat(index, pVar.f9526e);
                            break;
                        case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                            pVar.f9527f = typedArrayObtainStyledAttributes.getFloat(index, pVar.f9527f);
                            break;
                        case 49:
                            pVar.f9528g = typedArrayObtainStyledAttributes.getDimension(index, pVar.f9528g);
                            break;
                        case 50:
                            pVar.f9529h = typedArrayObtainStyledAttributes.getDimension(index, pVar.f9529h);
                            break;
                        case 51:
                            pVar.f9531j = typedArrayObtainStyledAttributes.getDimension(index, pVar.f9531j);
                            break;
                        case 52:
                            pVar.f9532k = typedArrayObtainStyledAttributes.getDimension(index, pVar.f9532k);
                            break;
                        case 53:
                            pVar.f9533l = typedArrayObtainStyledAttributes.getDimension(index, pVar.f9533l);
                            break;
                        case 54:
                            mVar.Y = typedArrayObtainStyledAttributes.getInt(index, mVar.Y);
                            break;
                        case 55:
                            mVar.Z = typedArrayObtainStyledAttributes.getInt(index, mVar.Z);
                            break;
                        case 56:
                            mVar.a0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.a0);
                            break;
                        case 57:
                            mVar.b0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.b0);
                            break;
                        case 58:
                            mVar.c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.c0);
                            break;
                        case 59:
                            mVar.d0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.d0);
                            break;
                        case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                            pVar.b = typedArrayObtainStyledAttributes.getFloat(index, pVar.b);
                            break;
                        case 61:
                            mVar.A = r(typedArrayObtainStyledAttributes, index, mVar.A);
                            break;
                        case 62:
                            mVar.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.B);
                            break;
                        case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                            mVar.C = typedArrayObtainStyledAttributes.getFloat(index, mVar.C);
                            break;
                        case 64:
                            nVar.b = r(typedArrayObtainStyledAttributes, index, nVar.b);
                            break;
                        case 65:
                            if (typedArrayObtainStyledAttributes.peekValue(index).type != 3) {
                                nVar.f9509d = androidx.constraintlayout.core.motion.utils.e.f9027d[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                            } else {
                                nVar.f9509d = typedArrayObtainStyledAttributes.getString(index);
                            }
                            break;
                        case 66:
                            nVar.f9511f = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 67:
                            nVar.f9513h = typedArrayObtainStyledAttributes.getFloat(index, nVar.f9513h);
                            break;
                        case 68:
                            oVar.f9522e = typedArrayObtainStyledAttributes.getFloat(index, oVar.f9522e);
                            break;
                        case 69:
                            mVar.e0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                            mVar.f0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                            break;
                        case 71:
                            Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                            break;
                        case 72:
                            mVar.g0 = typedArrayObtainStyledAttributes.getInt(index, mVar.g0);
                            break;
                        case 73:
                            mVar.h0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.h0);
                            break;
                        case 74:
                            mVar.k0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 75:
                            mVar.o0 = typedArrayObtainStyledAttributes.getBoolean(index, mVar.o0);
                            break;
                        case 76:
                            nVar.f9510e = typedArrayObtainStyledAttributes.getInt(index, nVar.f9510e);
                            break;
                        case 77:
                            mVar.l0 = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 78:
                            oVar.f9520c = typedArrayObtainStyledAttributes.getInt(index, oVar.f9520c);
                            break;
                        case 79:
                            nVar.f9512g = typedArrayObtainStyledAttributes.getFloat(index, nVar.f9512g);
                            break;
                        case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                            mVar.m0 = typedArrayObtainStyledAttributes.getBoolean(index, mVar.m0);
                            break;
                        case 81:
                            mVar.n0 = typedArrayObtainStyledAttributes.getBoolean(index, mVar.n0);
                            break;
                        case 82:
                            nVar.f9508c = typedArrayObtainStyledAttributes.getInteger(index, nVar.f9508c);
                            break;
                        case 83:
                            pVar.f9530i = r(typedArrayObtainStyledAttributes, index, pVar.f9530i);
                            break;
                        case 84:
                            nVar.f9515j = typedArrayObtainStyledAttributes.getInteger(index, nVar.f9515j);
                            break;
                        case 85:
                            nVar.f9514i = typedArrayObtainStyledAttributes.getFloat(index, nVar.f9514i);
                            break;
                        case 86:
                            int i5 = typedArrayObtainStyledAttributes.peekValue(index).type;
                            if (i5 == 1) {
                                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                nVar.f9518m = resourceId;
                                if (resourceId != -1) {
                                    nVar.f9517l = -2;
                                }
                            } else if (i5 != 3) {
                                nVar.f9517l = typedArrayObtainStyledAttributes.getInteger(index, nVar.f9518m);
                            } else {
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                nVar.f9516k = string;
                                if (string.indexOf(RemoteSettings.FORWARD_SLASH_STRING) <= 0) {
                                    nVar.f9517l = -1;
                                } else {
                                    nVar.f9518m = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                    nVar.f9517l = -2;
                                }
                            }
                            break;
                        case 87:
                            Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                            break;
                        case 88:
                        case 89:
                        case 90:
                        default:
                            Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                            break;
                        case 91:
                            mVar.r = r(typedArrayObtainStyledAttributes, index, mVar.r);
                            break;
                        case 92:
                            mVar.s = r(typedArrayObtainStyledAttributes, index, mVar.s);
                            break;
                        case 93:
                            mVar.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.M);
                            break;
                        case 94:
                            mVar.T = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, mVar.T);
                            break;
                        case 95:
                            s(mVar, typedArrayObtainStyledAttributes, index, 0);
                            break;
                        case 96:
                            s(mVar, typedArrayObtainStyledAttributes, index, 1);
                            break;
                        case 97:
                            mVar.p0 = typedArrayObtainStyledAttributes.getInt(index, mVar.p0);
                            break;
                    }
                    i2++;
                } else if (mVar.k0 != null) {
                    mVar.j0 = null;
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return lVar;
    }

    public static int r(TypedArray typedArray, int i2, int i3) {
        int resourceId = typedArray.getResourceId(i2, i3);
        return resourceId == -1 ? typedArray.getInt(i2, -1) : resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x003a  */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0048  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0056  */
    /* JADX WARN: Code duplicated, block: B:36:0x005a  */
    /* JADX WARN: Code duplicated, block: B:38:0x005e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    public static void s(Object obj, TypedArray typedArray, int i2, int i3) {
        int dimensionPixelSize;
        k kVar;
        m mVar;
        e eVar;
        if (obj == null) {
            return;
        }
        int i4 = typedArray.peekValue(i2).type;
        boolean z = true;
        int i5 = 0;
        if (i4 != 3) {
            if (i4 != 5) {
                dimensionPixelSize = typedArray.getInt(i2, 0);
                if (dimensionPixelSize == -4) {
                    i5 = -2;
                } else if (dimensionPixelSize == -3 || (dimensionPixelSize != -2 && dimensionPixelSize != -1)) {
                    z = false;
                }
                if (obj instanceof e) {
                    eVar = (e) obj;
                    if (i3 == 0) {
                        ((ViewGroup.MarginLayoutParams) eVar).width = i5;
                        eVar.W = z;
                        return;
                    } else {
                        ((ViewGroup.MarginLayoutParams) eVar).height = i5;
                        eVar.X = z;
                        return;
                    }
                }
                if (obj instanceof m) {
                    mVar = (m) obj;
                    if (i3 == 0) {
                        mVar.f9496c = i5;
                        mVar.m0 = z;
                        return;
                    } else {
                        mVar.f9497d = i5;
                        mVar.n0 = z;
                        return;
                    }
                }
                if (obj instanceof k) {
                    kVar = (k) obj;
                    if (i3 == 0) {
                        kVar.b(23, i5);
                        kVar.d(80, z);
                        return;
                    } else {
                        kVar.b(21, i5);
                        kVar.d(81, z);
                        return;
                    }
                }
                return;
            }
            dimensionPixelSize = typedArray.getDimensionPixelSize(i2, 0);
            z = false;
            i5 = dimensionPixelSize;
            if (obj instanceof e) {
                eVar = (e) obj;
                if (i3 == 0) {
                    ((ViewGroup.MarginLayoutParams) eVar).width = i5;
                    eVar.W = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) eVar).height = i5;
                    eVar.X = z;
                    return;
                }
            }
            if (obj instanceof m) {
                mVar = (m) obj;
                if (i3 == 0) {
                    mVar.f9496c = i5;
                    mVar.m0 = z;
                    return;
                } else {
                    mVar.f9497d = i5;
                    mVar.n0 = z;
                    return;
                }
            }
            if (obj instanceof k) {
                kVar = (k) obj;
                if (i3 == 0) {
                    kVar.b(23, i5);
                    kVar.d(80, z);
                    return;
                } else {
                    kVar.b(21, i5);
                    kVar.d(81, z);
                    return;
                }
            }
            return;
        }
        String string = typedArray.getString(i2);
        if (string == null) {
            return;
        }
        int iIndexOf = string.indexOf(61);
        int length = string.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = string.substring(0, iIndexOf);
        String strSubstring2 = string.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if ("ratio".equalsIgnoreCase(strTrim)) {
                if (obj instanceof e) {
                    e eVar2 = (e) obj;
                    if (i3 == 0) {
                        ((ViewGroup.MarginLayoutParams) eVar2).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) eVar2).height = 0;
                    }
                    t(eVar2, strTrim2);
                    return;
                }
                if (obj instanceof m) {
                    ((m) obj).z = strTrim2;
                    return;
                } else {
                    if (obj instanceof k) {
                        ((k) obj).c(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f2 = Float.parseFloat(strTrim2);
                    if (obj instanceof e) {
                        e eVar3 = (e) obj;
                        if (i3 == 0) {
                            ((ViewGroup.MarginLayoutParams) eVar3).width = 0;
                            eVar3.H = f2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) eVar3).height = 0;
                            eVar3.I = f2;
                            return;
                        }
                    }
                    if (obj instanceof m) {
                        m mVar2 = (m) obj;
                        if (i3 == 0) {
                            mVar2.f9496c = 0;
                            mVar2.V = f2;
                            return;
                        } else {
                            mVar2.f9497d = 0;
                            mVar2.U = f2;
                            return;
                        }
                    }
                    if (obj instanceof k) {
                        k kVar2 = (k) obj;
                        if (i3 == 0) {
                            kVar2.b(23, 0);
                            kVar2.a(f2, 39);
                            return;
                        } else {
                            kVar2.b(21, 0);
                            kVar2.a(f2, 40);
                            return;
                        }
                    }
                    return;
                }
                if ("parent".equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof e) {
                        e eVar4 = (e) obj;
                        if (i3 == 0) {
                            ((ViewGroup.MarginLayoutParams) eVar4).width = 0;
                            eVar4.R = fMax;
                            eVar4.L = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) eVar4).height = 0;
                            eVar4.S = fMax;
                            eVar4.M = 2;
                            return;
                        }
                    }
                    if (obj instanceof m) {
                        m mVar3 = (m) obj;
                        if (i3 == 0) {
                            mVar3.f9496c = 0;
                            mVar3.e0 = fMax;
                            mVar3.Y = 2;
                            return;
                        } else {
                            mVar3.f9497d = 0;
                            mVar3.f0 = fMax;
                            mVar3.Z = 2;
                            return;
                        }
                    }
                    if (obj instanceof k) {
                        k kVar3 = (k) obj;
                        if (i3 == 0) {
                            kVar3.b(23, 0);
                            kVar3.b(54, 2);
                        } else {
                            kVar3.b(21, 0);
                            kVar3.b(55, 2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void t(e eVar, String str) {
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i2 = 0;
            int i3 = -1;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (!strSubstring.equalsIgnoreCase("W")) {
                    i2 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                }
                i3 = i2;
                i2 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i2);
                    if (strSubstring2.length() > 0) {
                        Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i2, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f2 = Float.parseFloat(strSubstring3);
                        float f3 = Float.parseFloat(strSubstring4);
                        if (f2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            if (i3 == 1) {
                                Math.abs(f3 / f2);
                            } else {
                                Math.abs(f2 / f3);
                            }
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        eVar.G = str;
    }

    public static void u(l lVar, TypedArray typedArray) {
        char c2;
        int indexCount = typedArray.getIndexCount();
        k kVar = new k();
        kVar.f9477a = new int[10];
        kVar.b = new int[10];
        kVar.f9478c = 0;
        kVar.f9479d = new int[10];
        kVar.f9480e = new float[10];
        kVar.f9481f = 0;
        kVar.f9482g = new int[5];
        kVar.f9483h = new String[5];
        kVar.f9484i = 0;
        kVar.f9485j = new int[4];
        kVar.f9486k = new boolean[4];
        kVar.f9487l = 0;
        lVar.f9494h = kVar;
        n nVar = lVar.f9490d;
        nVar.f9507a = false;
        m mVar = lVar.f9491e;
        mVar.b = false;
        o oVar = lVar.f9489c;
        oVar.f9519a = false;
        p pVar = lVar.f9492f;
        pVar.f9523a = false;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArray.getIndex(i2);
            int i3 = f9537j.get(index);
            SparseIntArray sparseIntArray = f9536i;
            switch (i3) {
                case 2:
                    c2 = 5;
                    kVar.b(2, typedArray.getDimensionPixelSize(index, mVar.J));
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    c2 = 5;
                    break;
                case 5:
                    c2 = 5;
                    kVar.c(5, typedArray.getString(index));
                    break;
                case 6:
                    kVar.b(6, typedArray.getDimensionPixelOffset(index, mVar.D));
                    c2 = 5;
                    break;
                case 7:
                    kVar.b(7, typedArray.getDimensionPixelOffset(index, mVar.E));
                    c2 = 5;
                    break;
                case 8:
                    kVar.b(8, typedArray.getDimensionPixelSize(index, mVar.K));
                    c2 = 5;
                    break;
                case 11:
                    kVar.b(11, typedArray.getDimensionPixelSize(index, mVar.Q));
                    c2 = 5;
                    break;
                case 12:
                    kVar.b(12, typedArray.getDimensionPixelSize(index, mVar.R));
                    c2 = 5;
                    break;
                case 13:
                    kVar.b(13, typedArray.getDimensionPixelSize(index, mVar.N));
                    c2 = 5;
                    break;
                case 14:
                    kVar.b(14, typedArray.getDimensionPixelSize(index, mVar.P));
                    c2 = 5;
                    break;
                case 15:
                    kVar.b(15, typedArray.getDimensionPixelSize(index, mVar.S));
                    c2 = 5;
                    break;
                case 16:
                    kVar.b(16, typedArray.getDimensionPixelSize(index, mVar.O));
                    c2 = 5;
                    break;
                case 17:
                    kVar.b(17, typedArray.getDimensionPixelOffset(index, mVar.f9498e));
                    c2 = 5;
                    break;
                case 18:
                    kVar.b(18, typedArray.getDimensionPixelOffset(index, mVar.f9499f));
                    c2 = 5;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    kVar.a(typedArray.getFloat(index, mVar.f9500g), 19);
                    c2 = 5;
                    break;
                case 20:
                    kVar.a(typedArray.getFloat(index, mVar.x), 20);
                    c2 = 5;
                    break;
                case 21:
                    kVar.b(21, typedArray.getLayoutDimension(index, mVar.f9497d));
                    c2 = 5;
                    break;
                case 22:
                    kVar.b(22, f9535h[typedArray.getInt(index, oVar.b)]);
                    c2 = 5;
                    break;
                case 23:
                    kVar.b(23, typedArray.getLayoutDimension(index, mVar.f9496c));
                    c2 = 5;
                    break;
                case 24:
                    kVar.b(24, typedArray.getDimensionPixelSize(index, mVar.G));
                    c2 = 5;
                    break;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    kVar.b(27, typedArray.getInt(index, mVar.F));
                    c2 = 5;
                    break;
                case 28:
                    kVar.b(28, typedArray.getDimensionPixelSize(index, mVar.H));
                    c2 = 5;
                    break;
                case 31:
                    kVar.b(31, typedArray.getDimensionPixelSize(index, mVar.L));
                    c2 = 5;
                    break;
                case 34:
                    kVar.b(34, typedArray.getDimensionPixelSize(index, mVar.I));
                    c2 = 5;
                    break;
                case 37:
                    kVar.a(typedArray.getFloat(index, mVar.y), 37);
                    c2 = 5;
                    break;
                case 38:
                    int resourceId = typedArray.getResourceId(index, lVar.f9488a);
                    lVar.f9488a = resourceId;
                    kVar.b(38, resourceId);
                    c2 = 5;
                    break;
                case 39:
                    kVar.a(typedArray.getFloat(index, mVar.V), 39);
                    c2 = 5;
                    break;
                case 40:
                    kVar.a(typedArray.getFloat(index, mVar.U), 40);
                    c2 = 5;
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    kVar.b(41, typedArray.getInt(index, mVar.W));
                    c2 = 5;
                    break;
                case 42:
                    kVar.b(42, typedArray.getInt(index, mVar.X));
                    c2 = 5;
                    break;
                case 43:
                    kVar.a(typedArray.getFloat(index, oVar.f9521d), 43);
                    c2 = 5;
                    break;
                case 44:
                    kVar.d(44, true);
                    kVar.a(typedArray.getDimension(index, pVar.n), 44);
                    c2 = 5;
                    break;
                case 45:
                    kVar.a(typedArray.getFloat(index, pVar.f9524c), 45);
                    c2 = 5;
                    break;
                case 46:
                    kVar.a(typedArray.getFloat(index, pVar.f9525d), 46);
                    c2 = 5;
                    break;
                case 47:
                    kVar.a(typedArray.getFloat(index, pVar.f9526e), 47);
                    c2 = 5;
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    kVar.a(typedArray.getFloat(index, pVar.f9527f), 48);
                    c2 = 5;
                    break;
                case 49:
                    kVar.a(typedArray.getDimension(index, pVar.f9528g), 49);
                    c2 = 5;
                    break;
                case 50:
                    kVar.a(typedArray.getDimension(index, pVar.f9529h), 50);
                    c2 = 5;
                    break;
                case 51:
                    kVar.a(typedArray.getDimension(index, pVar.f9531j), 51);
                    c2 = 5;
                    break;
                case 52:
                    kVar.a(typedArray.getDimension(index, pVar.f9532k), 52);
                    c2 = 5;
                    break;
                case 53:
                    kVar.a(typedArray.getDimension(index, pVar.f9533l), 53);
                    c2 = 5;
                    break;
                case 54:
                    kVar.b(54, typedArray.getInt(index, mVar.Y));
                    c2 = 5;
                    break;
                case 55:
                    kVar.b(55, typedArray.getInt(index, mVar.Z));
                    c2 = 5;
                    break;
                case 56:
                    kVar.b(56, typedArray.getDimensionPixelSize(index, mVar.a0));
                    c2 = 5;
                    break;
                case 57:
                    kVar.b(57, typedArray.getDimensionPixelSize(index, mVar.b0));
                    c2 = 5;
                    break;
                case 58:
                    kVar.b(58, typedArray.getDimensionPixelSize(index, mVar.c0));
                    c2 = 5;
                    break;
                case 59:
                    kVar.b(59, typedArray.getDimensionPixelSize(index, mVar.d0));
                    c2 = 5;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    kVar.a(typedArray.getFloat(index, pVar.b), 60);
                    c2 = 5;
                    break;
                case 62:
                    kVar.b(62, typedArray.getDimensionPixelSize(index, mVar.B));
                    c2 = 5;
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    kVar.a(typedArray.getFloat(index, mVar.C), 63);
                    c2 = 5;
                    break;
                case 64:
                    kVar.b(64, r(typedArray, index, nVar.b));
                    c2 = 5;
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        kVar.c(65, typedArray.getString(index));
                    } else {
                        kVar.c(65, androidx.constraintlayout.core.motion.utils.e.f9027d[typedArray.getInteger(index, 0)]);
                    }
                    c2 = 5;
                    break;
                case 66:
                    kVar.b(66, typedArray.getInt(index, 0));
                    c2 = 5;
                    break;
                case 67:
                    kVar.a(typedArray.getFloat(index, nVar.f9513h), 67);
                    c2 = 5;
                    break;
                case 68:
                    kVar.a(typedArray.getFloat(index, oVar.f9522e), 68);
                    c2 = 5;
                    break;
                case 69:
                    kVar.a(typedArray.getFloat(index, 1.0f), 69);
                    c2 = 5;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                    kVar.a(typedArray.getFloat(index, 1.0f), 70);
                    c2 = 5;
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    c2 = 5;
                    break;
                case 72:
                    kVar.b(72, typedArray.getInt(index, mVar.g0));
                    c2 = 5;
                    break;
                case 73:
                    kVar.b(73, typedArray.getDimensionPixelSize(index, mVar.h0));
                    c2 = 5;
                    break;
                case 74:
                    kVar.c(74, typedArray.getString(index));
                    c2 = 5;
                    break;
                case 75:
                    kVar.d(75, typedArray.getBoolean(index, mVar.o0));
                    c2 = 5;
                    break;
                case 76:
                    kVar.b(76, typedArray.getInt(index, nVar.f9510e));
                    c2 = 5;
                    break;
                case 77:
                    kVar.c(77, typedArray.getString(index));
                    c2 = 5;
                    break;
                case 78:
                    kVar.b(78, typedArray.getInt(index, oVar.f9520c));
                    c2 = 5;
                    break;
                case 79:
                    kVar.a(typedArray.getFloat(index, nVar.f9512g), 79);
                    c2 = 5;
                    break;
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    kVar.d(80, typedArray.getBoolean(index, mVar.m0));
                    c2 = 5;
                    break;
                case 81:
                    kVar.d(81, typedArray.getBoolean(index, mVar.n0));
                    c2 = 5;
                    break;
                case 82:
                    kVar.b(82, typedArray.getInteger(index, nVar.f9508c));
                    c2 = 5;
                    break;
                case 83:
                    kVar.b(83, r(typedArray, index, pVar.f9530i));
                    c2 = 5;
                    break;
                case 84:
                    kVar.b(84, typedArray.getInteger(index, nVar.f9515j));
                    c2 = 5;
                    break;
                case 85:
                    kVar.a(typedArray.getFloat(index, nVar.f9514i), 85);
                    c2 = 5;
                    break;
                case 86:
                    int i4 = typedArray.peekValue(index).type;
                    if (i4 == 1) {
                        int resourceId2 = typedArray.getResourceId(index, -1);
                        nVar.f9518m = resourceId2;
                        kVar.b(89, resourceId2);
                        if (nVar.f9518m != -1) {
                            nVar.f9517l = -2;
                            kVar.b(88, -2);
                        }
                    } else if (i4 == 3) {
                        String string = typedArray.getString(index);
                        nVar.f9516k = string;
                        kVar.c(90, string);
                        if (nVar.f9516k.indexOf(RemoteSettings.FORWARD_SLASH_STRING) > 0) {
                            int resourceId3 = typedArray.getResourceId(index, -1);
                            nVar.f9518m = resourceId3;
                            kVar.b(89, resourceId3);
                            nVar.f9517l = -2;
                            kVar.b(88, -2);
                        } else {
                            nVar.f9517l = -1;
                            kVar.b(88, -1);
                        }
                    } else {
                        int integer = typedArray.getInteger(index, nVar.f9518m);
                        nVar.f9517l = integer;
                        kVar.b(88, integer);
                    }
                    c2 = 5;
                    break;
                case 87:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    c2 = 5;
                    break;
                case 93:
                    kVar.b(93, typedArray.getDimensionPixelSize(index, mVar.M));
                    c2 = 5;
                    break;
                case 94:
                    kVar.b(94, typedArray.getDimensionPixelSize(index, mVar.T));
                    c2 = 5;
                    break;
                case 95:
                    s(kVar, typedArray, index, 0);
                    c2 = 5;
                    break;
                case 96:
                    s(kVar, typedArray, index, 1);
                    c2 = 5;
                    break;
                case 97:
                    kVar.b(97, typedArray.getInt(index, mVar.p0));
                    c2 = 5;
                    break;
                case 98:
                    if (MotionLayout.C1) {
                        int resourceId4 = typedArray.getResourceId(index, lVar.f9488a);
                        lVar.f9488a = resourceId4;
                        if (resourceId4 == -1) {
                            lVar.b = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        lVar.b = typedArray.getString(index);
                    } else {
                        lVar.f9488a = typedArray.getResourceId(index, lVar.f9488a);
                    }
                    c2 = 5;
                    break;
                case 99:
                    kVar.d(99, typedArray.getBoolean(index, mVar.f9501h));
                    c2 = 5;
                    break;
            }
        }
    }

    public static String y(int i2) {
        switch (i2) {
            case 1:
                return "left";
            case 2:
                return ComposeSessionReplayConstants.CSS.RIGHT;
            case 3:
                return ComposeSessionReplayConstants.CSS.TOP;
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public final void a(MotionLayout motionLayout) {
        l lVar;
        int childCount = motionLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = motionLayout.getChildAt(i2);
            int id = childAt.getId();
            Integer numValueOf = Integer.valueOf(id);
            HashMap map = this.f9543g;
            if (!map.containsKey(numValueOf)) {
                Log.w("ConstraintSet", "id unknown " + in.swiggy.android.widgetlist.menufooter.di.a.y(childAt));
            } else if (this.f9542f && id == -1) {
                kotlinx.io.a.s("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            } else if (map.containsKey(Integer.valueOf(id)) && (lVar = (l) map.get(Integer.valueOf(id))) != null) {
                a.e(childAt, lVar.f9493g);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        c(constraintLayout);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public final void c(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        HashMap map = this.f9543g;
        HashSet<Integer> hashSet = new HashSet(map.keySet());
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = constraintLayout.getChildAt(i2);
            int id = childAt.getId();
            if (!map.containsKey(Integer.valueOf(id))) {
                Log.w("ConstraintSet", "id unknown " + in.swiggy.android.widgetlist.menufooter.di.a.y(childAt));
            } else {
                if (this.f9542f && id == -1) {
                    kotlinx.io.a.s("All children of ConstraintLayout must have ids to use ConstraintSet");
                    return;
                }
                if (id != -1) {
                    if (map.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        l lVar = (l) map.get(Integer.valueOf(id));
                        if (lVar != null) {
                            o oVar = lVar.f9489c;
                            m mVar = lVar.f9491e;
                            p pVar = lVar.f9492f;
                            if (childAt instanceof Barrier) {
                                mVar.i0 = 1;
                                Barrier barrier = (Barrier) childAt;
                                barrier.setId(id);
                                barrier.setType(mVar.g0);
                                barrier.setMargin(mVar.h0);
                                barrier.setAllowsGoneWidget(mVar.o0);
                                int[] iArr = mVar.j0;
                                if (iArr != null) {
                                    barrier.setReferencedIds(iArr);
                                } else {
                                    String str = mVar.k0;
                                    if (str != null) {
                                        int[] iArrL = l(barrier, str);
                                        mVar.j0 = iArrL;
                                        barrier.setReferencedIds(iArrL);
                                    }
                                }
                            }
                            e eVar = (e) childAt.getLayoutParams();
                            eVar.a();
                            lVar.b(eVar);
                            a.e(childAt, lVar.f9493g);
                            childAt.setLayoutParams(eVar);
                            if (oVar.f9520c == 0) {
                                childAt.setVisibility(oVar.b);
                            }
                            childAt.setAlpha(oVar.f9521d);
                            childAt.setRotation(pVar.b);
                            childAt.setRotationX(pVar.f9524c);
                            childAt.setRotationY(pVar.f9525d);
                            childAt.setScaleX(pVar.f9526e);
                            childAt.setScaleY(pVar.f9527f);
                            if (pVar.f9530i != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(pVar.f9530i);
                                if (viewFindViewById != null) {
                                    float bottom = (viewFindViewById.getBottom() + viewFindViewById.getTop()) / 2.0f;
                                    float right = (viewFindViewById.getRight() + viewFindViewById.getLeft()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left = right - childAt.getLeft();
                                        float top = bottom - childAt.getTop();
                                        childAt.setPivotX(left);
                                        childAt.setPivotY(top);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(pVar.f9528g)) {
                                    childAt.setPivotX(pVar.f9528g);
                                }
                                if (!Float.isNaN(pVar.f9529h)) {
                                    childAt.setPivotY(pVar.f9529h);
                                }
                            }
                            childAt.setTranslationX(pVar.f9531j);
                            childAt.setTranslationY(pVar.f9532k);
                            childAt.setTranslationZ(pVar.f9533l);
                            if (pVar.f9534m) {
                                childAt.setElevation(pVar.n);
                            }
                        }
                    } else {
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            l lVar2 = (l) map.get(num);
            if (lVar2 != null) {
                m mVar2 = lVar2.f9491e;
                if (mVar2.i0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    int[] iArr2 = mVar2.j0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = mVar2.k0;
                        if (str2 != null) {
                            int[] iArrL2 = l(barrier2, str2);
                            mVar2.j0 = iArrL2;
                            barrier2.setReferencedIds(iArrL2);
                        }
                    }
                    barrier2.setType(mVar2.g0);
                    barrier2.setMargin(mVar2.h0);
                    e eVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                    barrier2.m();
                    lVar2.b(eVarGenerateDefaultLayoutParams);
                    constraintLayout.addView(barrier2, eVarGenerateDefaultLayoutParams);
                }
                if (mVar2.f9495a) {
                    View guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    e eVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                    lVar2.b(eVarGenerateDefaultLayoutParams2);
                    constraintLayout.addView(guideline, eVarGenerateDefaultLayoutParams2);
                }
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = constraintLayout.getChildAt(i3);
            if (childAt2 instanceof b) {
                ((b) childAt2).f(constraintLayout);
            }
        }
    }

    public final void e(int i2, int i3) {
        l lVar;
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f9543g;
        if (!map.containsKey(numValueOf) || (lVar = (l) map.get(Integer.valueOf(i2))) == null) {
            return;
        }
        m mVar = lVar.f9491e;
        switch (i3) {
            case 1:
                mVar.f9503j = -1;
                mVar.f9502i = -1;
                mVar.G = -1;
                mVar.N = Integer.MIN_VALUE;
                break;
            case 2:
                mVar.f9505l = -1;
                mVar.f9504k = -1;
                mVar.H = -1;
                mVar.P = Integer.MIN_VALUE;
                break;
            case 3:
                mVar.n = -1;
                mVar.f9506m = -1;
                mVar.I = 0;
                mVar.O = Integer.MIN_VALUE;
                break;
            case 4:
                mVar.o = -1;
                mVar.p = -1;
                mVar.J = 0;
                mVar.Q = Integer.MIN_VALUE;
                break;
            case 5:
                mVar.q = -1;
                mVar.r = -1;
                mVar.s = -1;
                mVar.M = 0;
                mVar.T = Integer.MIN_VALUE;
                break;
            case 6:
                mVar.t = -1;
                mVar.u = -1;
                mVar.L = 0;
                mVar.S = Integer.MIN_VALUE;
                break;
            case 7:
                mVar.v = -1;
                mVar.w = -1;
                mVar.K = 0;
                mVar.R = Integer.MIN_VALUE;
                break;
            case 8:
                mVar.C = -1.0f;
                mVar.B = -1;
                mVar.A = -1;
                break;
            default:
                com.google.gson.internal.c.t("unknown constraint");
                break;
        }
    }

    public final void f(Context context, int i2) {
        g((ConstraintLayout) LayoutInflater.from(context).inflate(i2, (ViewGroup) null));
    }

    public final void g(ConstraintLayout constraintLayout) {
        int i2;
        HashMap map;
        int i3;
        q qVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap map2 = qVar.f9543g;
        map2.clear();
        int i4 = 0;
        while (i4 < childCount) {
            View childAt = constraintLayout.getChildAt(i4);
            e eVar = (e) childAt.getLayoutParams();
            int id = childAt.getId();
            if (qVar.f9542f && id == -1) {
                kotlinx.io.a.s("All children of ConstraintLayout must have ids to use ConstraintSet");
                return;
            }
            if (!map2.containsKey(Integer.valueOf(id))) {
                map2.put(Integer.valueOf(id), new l());
            }
            l lVar = (l) map2.get(Integer.valueOf(id));
            if (lVar == null) {
                i2 = childCount;
                map = map2;
                i3 = i4;
            } else {
                o oVar = lVar.f9489c;
                m mVar = lVar.f9491e;
                p pVar = lVar.f9492f;
                i2 = childCount;
                HashMap map3 = new HashMap();
                map = map2;
                Class<?> cls = childAt.getClass();
                i3 = i4;
                HashMap map4 = qVar.f9541e;
                for (String str : map4.keySet()) {
                    a aVar = (a) map4.get(str);
                    HashMap map5 = map4;
                    try {
                        if (str.equals("BackgroundColor")) {
                            map3.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                        } else {
                            map3.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                        }
                    } catch (IllegalAccessException e2) {
                        StringBuilder sbV = defpackage.w.v(" Custom Attribute \"", str, "\" not found on ");
                        sbV.append(cls.getName());
                        Log.e("TransitionLayout", sbV.toString(), e2);
                    } catch (NoSuchMethodException e3) {
                        Log.e("TransitionLayout", cls.getName() + " must have a method " + str, e3);
                    } catch (InvocationTargetException e4) {
                        StringBuilder sbV2 = defpackage.w.v(" Custom Attribute \"", str, "\" not found on ");
                        sbV2.append(cls.getName());
                        Log.e("TransitionLayout", sbV2.toString(), e4);
                    }
                    map4 = map5;
                }
                lVar.f9493g = map3;
                l.a(lVar, id, eVar);
                oVar.b = childAt.getVisibility();
                oVar.f9521d = childAt.getAlpha();
                pVar.b = childAt.getRotation();
                pVar.f9524c = childAt.getRotationX();
                pVar.f9525d = childAt.getRotationY();
                pVar.f9526e = childAt.getScaleX();
                pVar.f9527f = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || pivotY != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    pVar.f9528g = pivotX;
                    pVar.f9529h = pivotY;
                }
                pVar.f9531j = childAt.getTranslationX();
                pVar.f9532k = childAt.getTranslationY();
                pVar.f9533l = childAt.getTranslationZ();
                if (pVar.f9534m) {
                    pVar.n = childAt.getElevation();
                }
                if (childAt instanceof Barrier) {
                    Barrier barrier = (Barrier) childAt;
                    mVar.o0 = barrier.getAllowsGoneWidget();
                    mVar.j0 = barrier.getReferencedIds();
                    mVar.g0 = barrier.getType();
                    mVar.h0 = barrier.getMargin();
                }
            }
            i4 = i3 + 1;
            qVar = this;
            childCount = i2;
            map2 = map;
        }
    }

    public final void h(int i2, int i3, int i4, int i5) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f9543g;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i2), new l());
        }
        l lVar = (l) map.get(Integer.valueOf(i2));
        if (lVar == null) {
            return;
        }
        m mVar = lVar.f9491e;
        switch (i3) {
            case 1:
                if (i5 == 1) {
                    mVar.f9502i = i4;
                    mVar.f9503j = -1;
                    return;
                } else if (i5 != 2) {
                    com.facebook.appevents.h.h(y(i5), "left to ", " undefined");
                    return;
                } else {
                    mVar.f9503j = i4;
                    mVar.f9502i = -1;
                    return;
                }
            case 2:
                if (i5 == 1) {
                    mVar.f9504k = i4;
                    mVar.f9505l = -1;
                    return;
                } else if (i5 != 2) {
                    com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                    return;
                } else {
                    mVar.f9505l = i4;
                    mVar.f9504k = -1;
                    return;
                }
            case 3:
                if (i5 == 3) {
                    mVar.f9506m = i4;
                    mVar.n = -1;
                    mVar.q = -1;
                    mVar.r = -1;
                    mVar.s = -1;
                    return;
                }
                if (i5 != 4) {
                    com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                    return;
                }
                mVar.n = i4;
                mVar.f9506m = -1;
                mVar.q = -1;
                mVar.r = -1;
                mVar.s = -1;
                return;
            case 4:
                if (i5 == 4) {
                    mVar.p = i4;
                    mVar.o = -1;
                    mVar.q = -1;
                    mVar.r = -1;
                    mVar.s = -1;
                    return;
                }
                if (i5 != 3) {
                    com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                    return;
                }
                mVar.o = i4;
                mVar.p = -1;
                mVar.q = -1;
                mVar.r = -1;
                mVar.s = -1;
                return;
            case 5:
                if (i5 == 5) {
                    mVar.q = i4;
                    mVar.p = -1;
                    mVar.o = -1;
                    mVar.f9506m = -1;
                    mVar.n = -1;
                    return;
                }
                if (i5 == 3) {
                    mVar.r = i4;
                    mVar.p = -1;
                    mVar.o = -1;
                    mVar.f9506m = -1;
                    mVar.n = -1;
                    return;
                }
                if (i5 != 4) {
                    com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                    return;
                }
                mVar.s = i4;
                mVar.p = -1;
                mVar.o = -1;
                mVar.f9506m = -1;
                mVar.n = -1;
                return;
            case 6:
                if (i5 == 6) {
                    mVar.u = i4;
                    mVar.t = -1;
                    return;
                } else if (i5 != 7) {
                    com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                    return;
                } else {
                    mVar.t = i4;
                    mVar.u = -1;
                    return;
                }
            case 7:
                if (i5 == 7) {
                    mVar.w = i4;
                    mVar.v = -1;
                    return;
                } else if (i5 != 6) {
                    com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                    return;
                } else {
                    mVar.v = i4;
                    mVar.w = -1;
                    return;
                }
            default:
                throw new IllegalArgumentException(y(i3) + " to " + y(i5) + " unknown");
        }
    }

    public final void i(int i2, int i3, int i4, int i5, int i6) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f9543g;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i2), new l());
        }
        l lVar = (l) map.get(Integer.valueOf(i2));
        if (lVar == null) {
            return;
        }
        m mVar = lVar.f9491e;
        switch (i3) {
            case 1:
                if (i5 == 1) {
                    mVar.f9502i = i4;
                    mVar.f9503j = -1;
                } else if (i5 != 2) {
                    com.facebook.appevents.h.h(y(i5), "Left to ", " undefined");
                    return;
                } else {
                    mVar.f9503j = i4;
                    mVar.f9502i = -1;
                }
                mVar.G = i6;
                return;
            case 2:
                if (i5 == 1) {
                    mVar.f9504k = i4;
                    mVar.f9505l = -1;
                } else if (i5 != 2) {
                    com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                    return;
                } else {
                    mVar.f9505l = i4;
                    mVar.f9504k = -1;
                }
                mVar.H = i6;
                return;
            case 3:
                if (i5 == 3) {
                    mVar.f9506m = i4;
                    mVar.n = -1;
                    mVar.q = -1;
                    mVar.r = -1;
                    mVar.s = -1;
                } else {
                    if (i5 != 4) {
                        com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                        return;
                    }
                    mVar.n = i4;
                    mVar.f9506m = -1;
                    mVar.q = -1;
                    mVar.r = -1;
                    mVar.s = -1;
                }
                mVar.I = i6;
                return;
            case 4:
                if (i5 == 4) {
                    mVar.p = i4;
                    mVar.o = -1;
                    mVar.q = -1;
                    mVar.r = -1;
                    mVar.s = -1;
                } else {
                    if (i5 != 3) {
                        com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                        return;
                    }
                    mVar.o = i4;
                    mVar.p = -1;
                    mVar.q = -1;
                    mVar.r = -1;
                    mVar.s = -1;
                }
                mVar.J = i6;
                return;
            case 5:
                if (i5 == 5) {
                    mVar.q = i4;
                    mVar.p = -1;
                    mVar.o = -1;
                    mVar.f9506m = -1;
                    mVar.n = -1;
                    return;
                }
                if (i5 == 3) {
                    mVar.r = i4;
                    mVar.p = -1;
                    mVar.o = -1;
                    mVar.f9506m = -1;
                    mVar.n = -1;
                    return;
                }
                if (i5 != 4) {
                    com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                    return;
                }
                mVar.s = i4;
                mVar.p = -1;
                mVar.o = -1;
                mVar.f9506m = -1;
                mVar.n = -1;
                return;
            case 6:
                if (i5 == 6) {
                    mVar.u = i4;
                    mVar.t = -1;
                } else if (i5 != 7) {
                    com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                    return;
                } else {
                    mVar.t = i4;
                    mVar.u = -1;
                }
                mVar.L = i6;
                return;
            case 7:
                if (i5 == 7) {
                    mVar.w = i4;
                    mVar.v = -1;
                } else if (i5 != 6) {
                    com.facebook.appevents.h.h(y(i5), "right to ", " undefined");
                    return;
                } else {
                    mVar.v = i4;
                    mVar.w = -1;
                }
                mVar.K = i6;
                return;
            default:
                throw new IllegalArgumentException(y(i3) + " to " + y(i5) + " unknown");
        }
    }

    public final void j(int i2, int i3) {
        n(i2).f9491e.f9497d = i3;
    }

    public final void k(int i2, int i3) {
        n(i2).f9491e.f9496c = i3;
    }

    public final l n(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f9543g;
        if (!map.containsKey(numValueOf)) {
            map.put(Integer.valueOf(i2), new l());
        }
        return (l) map.get(Integer.valueOf(i2));
    }

    public final l o(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        HashMap map = this.f9543g;
        if (map.containsKey(numValueOf)) {
            return (l) map.get(Integer.valueOf(i2));
        }
        return null;
    }

    public final void p(Context context, int i2) {
        XmlResourceParser xml = context.getResources().getXml(i2);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    l lVarM = m(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        lVarM.f9491e.f9495a = true;
                    }
                    this.f9543g.put(Integer.valueOf(lVarM.f9488a), lVarM);
                }
            }
        } catch (IOException e2) {
            Log.e("ConstraintSet", "Error parsing resource: " + i2, e2);
        } catch (XmlPullParserException e3) {
            Log.e("ConstraintSet", "Error parsing resource: " + i2, e3);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void q(Context context, XmlResourceParser xmlResourceParser) {
        try {
            int eventType = xmlResourceParser.getEventType();
            l lVarM = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case -2025855158:
                            if (!name.equals("Layout")) {
                                continue;
                            } else {
                                if (lVarM == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                lVarM.f9491e.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1984451626:
                            if (!name.equals("Motion")) {
                                continue;
                            } else {
                                if (lVarM == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                lVarM.f9490d.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1962203927:
                            if (!name.equals("ConstraintOverride")) {
                                continue;
                            } else {
                                lVarM = m(context, Xml.asAttributeSet(xmlResourceParser), true);
                            }
                            break;
                        case -1269513683:
                            if (!name.equals("PropertySet")) {
                                continue;
                            } else {
                                if (lVarM == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                lVarM.f9489c.a(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -1238332596:
                            if (!name.equals("Transform")) {
                                continue;
                            } else {
                                if (lVarM == null) {
                                    throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                                }
                                lVarM.f9492f.b(context, Xml.asAttributeSet(xmlResourceParser));
                            }
                            break;
                        case -71750448:
                            if (!name.equals("Guideline")) {
                                continue;
                            } else {
                                lVarM = m(context, Xml.asAttributeSet(xmlResourceParser), false);
                                m mVar = lVarM.f9491e;
                                mVar.f9495a = true;
                                mVar.b = true;
                            }
                            break;
                        case 366511058:
                            if (!name.equals("CustomMethod")) {
                                continue;
                            }
                            break;
                        case 1331510167:
                            if (!name.equals("Barrier")) {
                                continue;
                            } else {
                                lVarM = m(context, Xml.asAttributeSet(xmlResourceParser), false);
                                lVarM.f9491e.i0 = 1;
                            }
                            break;
                        case 1791837707:
                            if (!name.equals("CustomAttribute")) {
                                continue;
                            }
                            break;
                        case 1803088381:
                            if (!name.equals("Constraint")) {
                                continue;
                            } else {
                                lVarM = m(context, Xml.asAttributeSet(xmlResourceParser), false);
                            }
                            break;
                        default:
                            continue;
                    }
                    if (lVarM == null) {
                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlResourceParser.getLineNumber());
                    }
                    a.d(context, xmlResourceParser, lVarM.f9493g);
                } else if (eventType == 3) {
                    String lowerCase = xmlResourceParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (!lowerCase.equals("guideline")) {
                                break;
                            }
                            break;
                        case -190376483:
                            if (!lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (!lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (!lowerCase.equals("constraintset")) {
                                continue;
                            } else {
                                return;
                            }
                            break;
                        default:
                            continue;
                    }
                    this.f9543g.put(Integer.valueOf(lVarM.f9488a), lVarM);
                    lVarM = null;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e2) {
            Log.e("ConstraintSet", "Error parsing XML resource", e2);
        } catch (XmlPullParserException e3) {
            Log.e("ConstraintSet", "Error parsing XML resource", e3);
        }
    }

    public final void v(int i2, String str) {
        n(i2).f9491e.z = str;
    }

    public final void w(int i2, int i3, int i4) {
        l lVarN = n(i2);
        switch (i3) {
            case 1:
                lVarN.f9491e.G = i4;
                break;
            case 2:
                lVarN.f9491e.H = i4;
                break;
            case 3:
                lVarN.f9491e.I = i4;
                break;
            case 4:
                lVarN.f9491e.J = i4;
                break;
            case 5:
                lVarN.f9491e.M = i4;
                break;
            case 6:
                lVarN.f9491e.L = i4;
                break;
            case 7:
                lVarN.f9491e.K = i4;
                break;
            default:
                com.google.gson.internal.c.t("unknown constraint");
                break;
        }
    }

    public final void x(int i2, int i3) {
        n(i2).f9489c.b = i3;
    }
}
