package in.swiggy.android.instamart.discovery.landing.compose.screen.api;

import android.net.Uri;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.instamart.repository.e;
import in.swiggy.android.instamart.repository.k;
import in.swiggy.android.tejas.feature.listing.splitcard.request.SplitCardRequestData;
import in.swiggy.koordinates.compass.core.b;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.i;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f53628a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f53629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.b f53630d;

    public a(e eVar, b bVar, k kVar, in.swiggy.android.instamart.repository.b bVar2) {
        eVar.getClass();
        bVar.getClass();
        kVar.getClass();
        bVar2.getClass();
        this.f53628a = eVar;
        this.b = bVar;
        this.f53629c = kVar;
        this.f53630d = bVar2;
    }

    public static final String a(Uri uri, String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = uri != null ? uri.getQueryParameter(str) : null;
            if (failure == null) {
                failure = "";
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (String) (failure instanceof Result.Failure ? "" : failure);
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
    public final Object b(String str, String str2, List list, String str3, SuspendLambda suspendLambda) {
        Object failure;
        String strA = this.f53630d.a(str);
        String strC = this.f53629c.c();
        SplitCardRequestData splitCardRequestData = null;
        if (StringsKt.K(strA, "instamart/category_listing_filter", false) || StringsKt.K(strA, "instamart/items_collection", false)) {
            try {
                kotlin.k kVar = Result.b;
                failure = Uri.parse(strA);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            Uri uri = (Uri) (failure instanceof Result.Failure ? null : failure);
            splitCardRequestData = new SplitCardRequestData(list, str3, a(uri, "itemsOffset"), a(uri, "filterId"), a(uri, "taxonomyType"), a(uri, "filterName"), a(uri, "categoryName"), a(uri, "collection.id"), Boolean.valueOf(a(uri, "collection.is_monetised").equals("true")), a(uri, "collection.view_context"), a(uri, "collection.theme"), null, Barcode.FORMAT_PDF417);
        }
        return i.k(this.f53628a.e(strA, str2, splitCardRequestData, strC), suspendLambda);
    }
}
