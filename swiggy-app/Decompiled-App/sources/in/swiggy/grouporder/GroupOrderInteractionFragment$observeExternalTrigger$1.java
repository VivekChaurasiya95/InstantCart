package in.swiggy.grouporder;

import android.content.Intent;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.grouporder.states.p;
import in.swiggy.grouporder.states.q;
import in.swiggy.grouporder.states.r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderInteractionFragment$observeExternalTrigger$1", f = "GroupOrderInteractionFragment.kt", l = {110}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GroupOrderInteractionFragment$observeExternalTrigger$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f84345a;
    public final /* synthetic */ GroupOrderInteractionFragment b;

    /* JADX INFO: renamed from: in.swiggy.grouporder.GroupOrderInteractionFragment$observeExternalTrigger$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.grouporder.GroupOrderInteractionFragment$observeExternalTrigger$1$1", f = "GroupOrderInteractionFragment.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/grouporder/states/i;", "it", "", "<anonymous>", "(Lin/swiggy/grouporder/states/i;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.grouporder.states.i, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f84346a;
        public final /* synthetic */ GroupOrderInteractionFragment b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(GroupOrderInteractionFragment groupOrderInteractionFragment, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = groupOrderInteractionFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f84346a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.grouporder.states.i) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            in.swiggy.grouporder.states.i iVar = (in.swiggy.grouporder.states.i) this.f84346a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            boolean z = iVar instanceof q;
            GroupOrderInteractionFragment groupOrderInteractionFragment = this.b;
            if (z) {
                String str = ((q) iVar).f84578a;
                kotlin.reflect.k[] kVarArr = GroupOrderInteractionFragment.X;
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", str);
                groupOrderInteractionFragment.startActivity(Intent.createChooser(intent, null));
            } else if (iVar instanceof in.swiggy.grouporder.states.e) {
                groupOrderInteractionFragment.dismissAllowingStateLoss();
            } else if (iVar instanceof p) {
                groupOrderInteractionFragment.getParentFragmentManager().setFragmentResult("interaction_request", com.facebook.appevents.cloudbridge.c.g(new Pair("menu_refresh_request", Boolean.TRUE)));
                groupOrderInteractionFragment.dismissAllowingStateLoss();
            } else if (iVar instanceof r) {
                r rVar = (r) iVar;
                kotlin.reflect.k[] kVarArr2 = GroupOrderInteractionFragment.X;
                if (groupOrderInteractionFragment.getF30397e() != null) {
                    CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(groupOrderInteractionFragment.getString(in.swiggy.android.grouporder.e.group_order_replace_cart_title), groupOrderInteractionFragment.getString(in.swiggy.android.grouporder.e.group_order_replace_cart_body, rVar.f84579a, rVar.b), groupOrderInteractionFragment.getString(in.swiggy.android.grouporder.e.group_order_replace_cart_positive), groupOrderInteractionFragment.getString(in.swiggy.android.grouporder.e.group_order_replace_cart_negative), ThemeType.LIGHT, 768);
                    customDialogV4N.Q = new in.swiggy.dls.do_component_kit.offerwidget.v3.d(rVar, 2);
                    in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, groupOrderInteractionFragment.getChildFragmentManager(), "group_order_replace_cart_dialog", false);
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupOrderInteractionFragment$observeExternalTrigger$1(GroupOrderInteractionFragment groupOrderInteractionFragment, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = groupOrderInteractionFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GroupOrderInteractionFragment$observeExternalTrigger$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GroupOrderInteractionFragment$observeExternalTrigger$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f84345a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            kotlin.reflect.k[] kVarArr = GroupOrderInteractionFragment.X;
            GroupOrderInteractionFragment groupOrderInteractionFragment = this.b;
            e0 e0Var = groupOrderInteractionFragment.u1().E;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(groupOrderInteractionFragment, null);
            this.f84345a = 1;
            if (kotlinx.coroutines.flow.i.h(e0Var, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
