package in.swiggy.android.compose.instamart.print.viewmodel;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintPreviewViewModel$confirmDeleteDocument$1", f = "InstamartPrintPreviewViewModel.kt", l = {998}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintPreviewViewModel$confirmDeleteDocument$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33591a;
    public final /* synthetic */ k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f33592c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f33593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f33594e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintPreviewViewModel$confirmDeleteDocument$1(k kVar, ArrayList arrayList, String str, String str2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = kVar;
        this.f33592c = arrayList;
        this.f33593d = str;
        this.f33594e = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintPreviewViewModel$confirmDeleteDocument$1(this.b, this.f33592c, this.f33593d, this.f33594e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintPreviewViewModel$confirmDeleteDocument$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [in.swiggy.android.compose.instamart.print.viewmodel.j] */
    /* JADX WARN: Type inference failed for: r7v1, types: [in.swiggy.android.compose.instamart.print.viewmodel.j] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33591a;
        final int i3 = 1;
        if (i2 == 0) {
            kotlin.l.b(obj);
            final int i4 = 0;
            final k kVar = this.b;
            final String str = this.f33593d;
            final String str2 = this.f33594e;
            ?? r7 = new Function0() { // from class: in.swiggy.android.compose.instamart.print.viewmodel.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    String str3 = str2;
                    String str4 = str;
                    k kVar2 = kVar;
                    switch (i5) {
                        case 0:
                            kVar2.Y3(str4, str3, true, false);
                            break;
                        default:
                            kVar2.Y3(str4, str3, false, false);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            ?? r1 = new Function0() { // from class: in.swiggy.android.compose.instamart.print.viewmodel.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i3;
                    String str3 = str2;
                    String str4 = str;
                    k kVar2 = kVar;
                    switch (i5) {
                        case 0:
                            kVar2.Y3(str4, str3, true, false);
                            break;
                        default:
                            kVar2.Y3(str4, str3, false, false);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            this.f33591a = 1;
            if (kVar.W3(this.f33592c, r7, r1, this) == coroutineSingletons) {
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
