package in.swiggy.android.swiggylynx.plugin.quizplugin;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.swiggy.lynx.model.request.f;
import defpackage.w;
import in.swiggy.android.feature.collection.CollectionActivity;
import in.swiggy.android.feature.collection.v0;
import in.swiggy.android.swiggylynx.model.gifting.GiftingProfilingMetaData;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress.Params;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.quizprogress.QuizProgressUpdatePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final a Companion = a.f65678a;

    /* JADX WARN: Code duplicated, block: B:12:0x0039 A[PHI: r3
  0x0039: PHI (r3v1 java.lang.Object) = (r3v18 java.lang.Object), (r3v17 java.lang.Object) binds: [B:8:0x002b, B:10:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, kotlinx.serialization.json.a, kotlinx.serialization.json.b] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v4, types: [in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [kotlinx.serialization.b] */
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
    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        boolean zE;
        Object obj;
        boolean z;
        KSerializer kSerializerSerializer;
        l lVar;
        Exception exc;
        ?? r3;
        String str;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (!Intrinsics.e(dVar, a.b)) {
            return;
        }
        f fVar = cVar.f26938c;
        fVar.getClass();
        QuizProgressUpdatePayload quizProgressUpdatePayload = (QuizProgressUpdatePayload) fVar;
        Params params = quizProgressUpdatePayload.f65810a;
        if (params != null) {
            Boolean bool = params.f65808e;
            obj = Boolean.TRUE;
            zE = Intrinsics.e(bool, obj);
        } else {
            zE = false;
        }
        if (zE) {
            obj = "GIFTING_PROFILING";
            if (Intrinsics.e(params.f65807d, "GIFTING_PROFILING")) {
                z = true;
                kSerializerSerializer = obj;
            } else {
                z = false;
                kSerializerSerializer = obj;
            }
        } else {
            z = false;
            kSerializerSerializer = obj;
        }
        String str2 = cVar.b;
        if (!z) {
            str2.getClass();
            ((d) this).b.t(quizProgressUpdatePayload);
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str2, 0, null, aVar, aVar.serializer());
            return;
        }
        d dVar2 = (d) this;
        AppCompatActivity appCompatActivity = dVar2.f65679c;
        str2.getClass();
        GiftingProfilingMetaData giftingProfilingMetaData = null;
        if (params != null) {
            try {
                lVar = params.f65809f;
            } catch (Exception e2) {
                exc = e2;
                r3 = swiggyLynxWebView;
                String strK = w.k("Failed to process gifting profiling: ", exc.getMessage());
                com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                r3.a(str2, 1, strK, aVar2, aVar2.serializer());
            }
        } else {
            lVar = null;
        }
        if (lVar != null) {
            try {
                ?? r2 = kotlinx.serialization.json.b.f88604d;
                r2.getClass();
                kSerializerSerializer = GiftingProfilingMetaData.INSTANCE.serializer();
                giftingProfilingMetaData = (GiftingProfilingMetaData) r2.a(kSerializerSerializer, lVar);
            } catch (Exception e3) {
                in.swiggy.android.commons.utils.w.l("QuizPlugin", e3);
            }
        }
        try {
            if (giftingProfilingMetaData != null) {
                try {
                    appCompatActivity.setResult(0, new Intent());
                    dVar2.f65681e.invoke();
                    if (dVar2.f65680d != null && (str = giftingProfilingMetaData.f64912a) != null && !StringsKt.T(str)) {
                        int i2 = CollectionActivity.M;
                        v0.f(appCompatActivity, str, giftingProfilingMetaData);
                    }
                    com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                    ?? r4 = swiggyLynxWebView;
                    r4.b(str2, 0, null, aVar3, aVar3.serializer());
                    kSerializerSerializer = r4;
                } catch (Exception e4) {
                    e = e4;
                    kSerializerSerializer = swiggyLynxWebView;
                    exc = e;
                    r3 = kSerializerSerializer;
                    String strK2 = w.k("Failed to process gifting profiling: ", exc.getMessage());
                    com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                    r3.a(str2, 1, strK2, aVar4, aVar4.serializer());
                }
            } else {
                ?? r5 = swiggyLynxWebView;
                com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
                r5.a(str2, 1, "Invalid gifting profiling metadata", aVar5, aVar5.serializer());
                kSerializerSerializer = r5;
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    default void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    default void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    default boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}
