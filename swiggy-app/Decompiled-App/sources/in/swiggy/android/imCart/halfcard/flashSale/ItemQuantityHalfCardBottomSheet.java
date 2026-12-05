package in.swiggy.android.imCart.halfcard.flashSale;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.work.impl.model.p;
import com.appsflyer.attribution.RequestError;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.imCart.n0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlin.reflect.k;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/imCart/halfcard/flashSale/ItemQuantityHalfCardBottomSheet;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/imCart/halfcard/flashSale/d;", "Lin/swiggy/android/imCart/databinding/g;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/a", "instamart-cart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemQuantityHalfCardBottomSheet extends BaseBottomSheetDialogFragment<d, in.swiggy.android.imCart.databinding.g> {
    public static final in.swiggy.android.commonapp.navigator.a b2;
    public static final /* synthetic */ k[] c2;
    public final in.swiggy.android.commonapp.navigator.a Z1;
    public final in.swiggy.android.mvvm.utils.f a2;

    /* JADX INFO: renamed from: in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet$onViewCreated$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet$onViewCreated$1", f = "ItemQuantityHalfCardBottomSheet.kt", l = {33}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52340a;

        public AnonymousClass1(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return ItemQuantityHalfCardBottomSheet.this.new AnonymousClass1(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f52340a;
            if (i2 == 0) {
                l.b(obj);
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet = ItemQuantityHalfCardBottomSheet.this;
                kotlinx.coroutines.flow.d0 d0Var = ((d) itemQuantityHalfCardBottomSheet.E1()).s;
                b bVar = new b(itemQuantityHalfCardBottomSheet);
                this.f52340a = 1;
                if (d0Var.f87958a.collect(bVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            p.e();
            return null;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet$onViewCreated$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.halfcard.flashSale.ItemQuantityHalfCardBottomSheet$onViewCreated$2", f = "ItemQuantityHalfCardBottomSheet.kt", l = {RequestError.NO_DEV_KEY}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f52341a;
        public /* synthetic */ Object b;

        public AnonymousClass2(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass2 anonymousClass2 = ItemQuantityHalfCardBottomSheet.this.new AnonymousClass2(dVar);
            anonymousClass2.b = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            d0 d0Var = (d0) this.b;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f52341a;
            if (i2 == 0) {
                l.b(obj);
                ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet = ItemQuantityHalfCardBottomSheet.this;
                kotlinx.coroutines.flow.b bVar = ((d) itemQuantityHalfCardBottomSheet.E1()).u;
                b bVar2 = new b(d0Var, itemQuantityHalfCardBottomSheet);
                this.b = null;
                this.f52341a = 1;
                if (bVar.collect(bVar2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(ItemQuantityHalfCardBottomSheet.class, "bundle", "getBundle()Landroid/os/Bundle;", 0);
        q.f87457a.getClass();
        c2 = new k[]{mutablePropertyReference1Impl, new PropertyReference1Impl(ItemQuantityHalfCardBottomSheet.class, "callback", "getCallback()Lin/swiggy/android/imCart/halfcard/FlashSaleBottomSheetActionListener;", 0)};
        b2 = new in.swiggy.android.commonapp.navigator.a(22);
    }

    public ItemQuantityHalfCardBottomSheet() {
        super(n0.layout_flash_sale_redemption_limit_exceeded_card, q.a(d.class));
        this.Z1 = in.swiggy.android.instamart_widgets.di.a.g(this);
        this.a2 = new in.swiggy.android.mvvm.utils.f(this, in.swiggy.android.imCart.halfcard.a.class);
    }

    public static final void L1(ItemQuantityHalfCardBottomSheet itemQuantityHalfCardBottomSheet, Bundle bundle) {
        itemQuantityHalfCardBottomSheet.Z1.C(itemQuantityHalfCardBottomSheet, c2[0], bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((d) E1()).W3();
        ((d) E1()).X3();
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(null), 3);
        if (((d) E1()).T3()) {
            n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass2(null), 3);
        }
    }
}
