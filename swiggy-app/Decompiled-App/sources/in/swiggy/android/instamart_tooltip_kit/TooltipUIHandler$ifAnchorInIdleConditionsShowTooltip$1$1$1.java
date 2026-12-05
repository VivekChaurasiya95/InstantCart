package in.swiggy.android.instamart_tooltip_kit;

import android.graphics.Rect;
import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.mndutils.datamodel.LabelViewAttributes;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_tooltip_kit.TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$1$1", f = "TooltipUIHandler.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q1 f54312a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f54313c;

    /* JADX INFO: renamed from: in.swiggy.android.instamart_tooltip_kit.TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$1$1$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<LabelViewAttributes> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ((q1) this.receiver).a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$1$1(q1 q1Var, View view, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f54312a = q1Var;
        this.b = view;
        this.f54313c = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$1$1(this.f54312a, this.b, this.f54313c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        q1 q1Var = this.f54312a;
        Function0 function0 = q1Var.f54421h;
        if (function0 != null && !((Boolean) function0.invoke()).booleanValue()) {
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
            u.D();
            return Unit.f87273a;
        }
        ToolTipTargetData toolTipTargetData = q1Var.f54417d;
        ToolTipType toolTipType = toolTipTargetData != null ? toolTipTargetData.f57105a : null;
        int i2 = toolTipType == null ? -1 : p1.f54409a[toolTipType.ordinal()];
        boolean z = false;
        View view = this.b;
        if (i2 == 1) {
            view.getClass();
            if (view.getWidth() > 0 && view.getHeight() > 0) {
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    int width = (int) (view.getWidth() * 0.7f);
                    int height = (int) (view.getHeight() * 0.7f);
                    if (rect.width() >= width && rect.height() >= height) {
                        z = true;
                    }
                }
            }
        } else {
            view.getClass();
            Rect rect2 = new Rect();
            if (view.getGlobalVisibleRect(rect2) && rect2.width() >= view.getWidth() && rect2.height() >= view.getHeight()) {
                z = true;
            }
        }
        boolean z2 = this.f54313c;
        boolean zHasWindowFocus = z2 ? view.hasWindowFocus() : true;
        BucketKey$BucketKeyValue bucketKey$BucketKeyValue2 = u.f54442a;
        view.getClass();
        Rect rect3 = new Rect();
        view.getGlobalVisibleRect(rect3);
        boolean zC = u.c(rect3);
        boolean z3 = u.f54446f;
        if (z && zHasWindowFocus && zC && !z3) {
            if (z2) {
                LabelViewAttributes labelViewAttributesA = q1Var.a();
                ToolTipTargetData toolTipTargetData2 = q1Var.f54417d;
                if (toolTipTargetData2 != null) {
                    toolTipTargetData2.f57108e = new in.swiggy.android.fragments.scenesOnboarding.c(labelViewAttributesA, 26);
                }
            } else {
                ToolTipTargetData toolTipTargetData3 = q1Var.f54417d;
                if (toolTipTargetData3 != null) {
                    toolTipTargetData3.f57108e = new AnonymousClass2(0, q1Var, q1.class, "getBadgeAttributes", "getBadgeAttributes()Lin/swiggy/android/mndutils/datamodel/LabelViewAttributes;", 0);
                }
            }
            u.C(q1Var.f54417d, q1Var.f54419f, q1Var.f54415a, q1Var.b);
        } else {
            u.D();
        }
        return Unit.f87273a;
    }
}
