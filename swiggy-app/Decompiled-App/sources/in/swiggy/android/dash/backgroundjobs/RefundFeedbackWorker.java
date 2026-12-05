package in.swiggy.android.dash.backgroundjobs;

import android.content.Context;
import androidx.work.RxWorker;
import androidx.work.WorkerParameters;
import com.google.gson.reflect.TypeToken;
import in.juspay.airborne.ota.h;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.dls.f;
import in.swiggy.android.tejas.feature.order.refund.c;
import io.reactivex.internal.operators.maybe.e;
import io.reactivex.internal.operators.single.a;
import io.reactivex.internal.operators.single.b;
import io.reactivex.t;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/dash/backgroundjobs/RefundFeedbackWorker;", "Landroidx/work/RxWorker;", "Landroid/content/Context;", "arg0", "Landroidx/work/WorkerParameters;", "arg1", "Lin/swiggy/android/tejas/feature/order/refund/c;", "refundDetailsManager", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lin/swiggy/android/tejas/feature/order/refund/c;)V", "dash"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RefundFeedbackWorker extends RxWorker {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f40763f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefundFeedbackWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull c cVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        cVar.getClass();
        this.f40763f = cVar;
    }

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
    @Override // androidx.work.RxWorker
    public final t a() {
        String strB = getInputData().b("request");
        Map map = null;
        Object objB = null;
        if (strB != null) {
            try {
                in.swiggy.android.commons.utils.gson.c cVarU = m.u();
                cVarU.getClass();
                objB = cVarU.b(strB, new TypeToken<Map<String, ? extends String>>() { // from class: in.swiggy.android.dash.backgroundjobs.RefundFeedbackWorker$createWork$$inlined$toClass$1
                }.getType());
            } catch (Throwable th) {
                w.l("Extension", th);
            }
            map = (Map) objB;
        }
        return (getRunAttemptCount() >= 3 || map == null) ? new e(new h(1), 4) : new a(new b(this.f40763f.d(map), new f(new in.swiggy.android.dagger.generated.c(3), 17), 2), new com.squareup.wire.a(11), 3);
    }
}
