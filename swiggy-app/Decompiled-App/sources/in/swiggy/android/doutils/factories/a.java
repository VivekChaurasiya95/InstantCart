package in.swiggy.android.doutils.factories;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.utils.contextservice.b;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.compose.search.result.filters.v;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mndutils.i;
import in.swiggy.android.mndutils.l;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.error.g;
import in.swiggy.android.tejas.commons.error.j;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.commons.error.s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.doutils.viewmodels.a f47365a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f47366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f47367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f47368e;

    public a(in.swiggy.android.doutils.viewmodels.a aVar, Function0 function0, String str) {
        str.getClass();
        this.f47365a = aVar;
        this.b = function0;
    }

    public final k a() {
        k kVar = this.f47367d;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void b(s sVar, in.swiggy.android.logging.error.a aVar) {
        in.swiggy.android.doutils.viewmodels.a aVar2 = this.f47365a;
        ObservableInt observableInt = aVar2.o;
        ObservableField observableField = aVar2.f47375j;
        ObservableField observableField2 = aVar2.f47377l;
        ObservableField observableField3 = aVar2.q;
        sVar.getClass();
        c cVar = this.f47366c;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        if (((b) cVar).J()) {
            String string = a().getString(l.scene_refresh);
            String string2 = a().getString(l.somethings_off_error);
            String string3 = a().getString(l.somethings_off_error_desc);
            observableField3.f(string);
            observableField.f(string2);
            observableField2.f(string3);
            observableInt.f(i.scene_table_error);
        } else {
            String string4 = a().getString(l.try_again);
            String string5 = a().getString(l.dls_ck_scenes_connection_error_title);
            String string6 = a().getString(l.dls_ck_scenes_connection_error_desc);
            observableField3.f(string4);
            observableField.f(string5);
            observableField2.f(string6);
            observableInt.f(i.scene_table_with_bottle_error);
        }
        aVar2.f47376k.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS);
        aVar2.f47378m.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        aVar2.f47373h.f(in.swiggy.android.instamart_widgets.di.b.V("#201D25", 0));
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (sVar instanceof g) {
            ref$ObjectRef.f87429a = "internal-server-error";
        } else if (sVar instanceof j) {
            ref$ObjectRef.f87429a = "click-location-unserviceable-retry";
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.c) {
            ref$ObjectRef.f87429a = "service-error";
        } else if (sVar instanceof q) {
            c cVar2 = this.f47366c;
            if (cVar2 == null) {
                Intrinsics.l("contextService");
                throw null;
            }
            if (((b) cVar2).J()) {
                ref$ObjectRef.f87429a = "miscellaneous_error";
            } else {
                ref$ObjectRef.f87429a = "internet-error";
            }
        } else {
            ref$ObjectRef.f87429a = "miscellaneous_error";
        }
        String str = (String) observableField2.b;
        String str2 = (String) observableField3.b;
        in.swiggy.android.analytics.interfaces.a aVar3 = this.f47368e;
        if (aVar3 == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        in.swiggy.android.logging.error.b.e(aVar3, "do_scenes_error_alert", str, (String) ref$ObjectRef.f87429a, aVar, null, null, 96);
        aVar2.f47371f = new v(this, str, str2, ref$ObjectRef, aVar, 6);
    }
}
