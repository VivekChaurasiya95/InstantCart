package in.swiggy.android.dodigitalmenu.viewmodel;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.dinersone.feature.dineout.parentcategory.model.ParentCategoryWithTransitionEntity;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ParentCategoryWithTransitionEntity f46451a;
    public final in.swiggy.android.mndutils.interfaces.p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f46452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f46453d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f46454e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public v f46456g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s f46457h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public t f46458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f46459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f46460k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference f46461l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f46462m;

    public m0(ParentCategoryWithTransitionEntity parentCategoryWithTransitionEntity, in.swiggy.android.mndutils.interfaces.p pVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.dls.imageloading.h hVar, in.swiggy.android.dls.imageloading.g gVar, in.swiggy.android.analytics.interfaces.a aVar, String str) {
        parentCategoryWithTransitionEntity.getClass();
        pVar.getClass();
        cVar.getClass();
        hVar.getClass();
        gVar.getClass();
        aVar.getClass();
        str.getClass();
        this.f46451a = parentCategoryWithTransitionEntity;
        this.b = pVar;
        this.f46452c = cVar;
        this.f46453d = hVar;
        this.f46454e = gVar;
        this.f46455f = aVar;
        this.f46456g = null;
        this.f46457h = null;
        this.f46458i = null;
        this.f46462m = LazyKt.lazy(new f0(this, 1));
    }

    public static final String a(m0 m0Var, String str) {
        m0Var.getClass();
        try {
            try {
                JSONObject jSONObject = (StringsKt.T(str) || str.equals("{}")) ? new JSONObject() : new JSONObject(str);
                String str2 = m0Var.f46459j;
                if (str2 != null) {
                    jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2);
                }
                String str3 = m0Var.f46460k;
                if (str3 != null) {
                    jSONObject.put("table_id", str3);
                }
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                return string;
            } catch (Exception unused) {
                str.getClass();
                return str;
            }
        } catch (Exception unused2) {
            JSONObject jSONObject2 = new JSONObject();
            String str4 = m0Var.f46459j;
            if (str4 != null) {
                jSONObject2.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str4);
            }
            String str5 = m0Var.f46460k;
            if (str5 != null) {
                jSONObject2.put("table_id", str5);
            }
            str = JSONObjectInstrumentation.toString(jSONObject2);
            str.getClass();
            return str;
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        WeakReference weakReference = this.f46461l;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f46461l = null;
    }
}
