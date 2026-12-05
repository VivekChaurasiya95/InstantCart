package in.swiggy.android.floatingcta;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class FloatingCtaUseCase$buildSectionIndexFromAnchors$2$1 extends FunctionReferenceImpl implements Function1<a, Unit> {
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        Object failure;
        a aVar = (a) obj;
        aVar.getClass();
        g gVar = (g) this.receiver;
        gVar.b();
        gVar.f(aVar);
        Function0 function0 = gVar.C;
        int iIntValue = function0 != null ? ((Number) function0.invoke()).intValue() : 0;
        Function2 function2 = gVar.B;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(aVar.b), Integer.valueOf(iIntValue));
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = gVar.f50730a;
        Function0 function1 = gVar.D;
        if (function1 == null || (str = (String) function1.invoke()) == null) {
            str = "";
        }
        String str2 = str;
        String str3 = aVar.f50706a;
        List<a> list = (List) gVar.w.getValue();
        Object obj2 = "-";
        if (!list.isEmpty()) {
            try {
                k kVar = Result.b;
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (a aVar3 : list) {
                    jSONArray.put(new JSONObject().put(aVar3.f50706a, aVar3.f50708d));
                }
                JSONObject jSONObjectPut = jSONObject.put(in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.CATEGORIES_XP_KEY, jSONArray);
                failure = jSONObjectPut == null ? jSONObjectPut.toString() : JSONObjectInstrumentation.toString(jSONObjectPut);
            } catch (Throwable th) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            k kVar3 = Result.b;
            obj2 = (String) (failure instanceof Result.Failure ? "-" : failure);
        }
        gVar.f50730a.d(aVar2.f(9999, str2, "click-explore-category", str3, obj2));
        return Unit.f87273a;
    }
}
