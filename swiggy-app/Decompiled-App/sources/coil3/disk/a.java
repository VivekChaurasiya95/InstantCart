package coil3.disk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.databinding.ObservableInt;
import androidx.navigation.p0;
import com.google.mlkit.genai.common.GenAiException;
import com.squareup.wire.Message;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.FieldBinding;
import com.swiggy.android.dw.renderer.compose.view.o;
import com.swiggy.android.dw.renderer.view.utils.analytics.m;
import com.swiggy.android.dw.schema.model.v2.m1;
import in.juspay.hypersdk.services.HyperPaymentsServices;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.address.searchLocation.sources.common.AddressType;
import in.swiggy.address.searchLocation.sources.data.k;
import in.swiggy.android.accounts.components.data.header.p;
import in.swiggy.android.commonapp.search.compose.result.s;
import in.swiggy.android.commonapp_kit.feature.home.recordpermission.RecordPermissionDialog;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.rating.ui.InstamartRatingActivity;
import in.swiggy.android.permission.j;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.serialization.json.d0;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.z;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13564a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f13564a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p0 p0Var;
        int i2 = this.f13564a;
        eVar = null;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = null;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((e) obj2).f13585l = true;
                return Unit.f87273a;
            case 1:
                return FieldBinding.getBuilderGetter$lambda$3((WireField) obj2, (Message.Builder) obj);
            case 2:
                return FieldBinding.getBuilderGetter$lambda$4((Field) obj2, (Message.Builder) obj);
            case 3:
                return FieldBinding.getInstanceGetter$lambda$6((Method) obj2, (Message) obj);
            case 4:
                return FieldBinding.getInstanceGetter$lambda$7((FieldBinding) obj2, (Message) obj);
            case 5:
                ((o) obj2).a(((Long) obj).longValue());
                return Unit.f87273a;
            case 6:
                com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = (com.swiggy.android.dw.renderer.view.ui.behaviour.c) obj2;
                View view = (View) obj;
                view.getClass();
                cVar.s = true;
                com.swiggy.android.dw.renderer.view.h hVar = cVar.f25717a;
                m1 m1Var = cVar.b;
                m mVar = new m(m1Var != null ? m1Var.a() : null, new WeakReference(view));
                hVar.getClass();
                hVar.f25700k.a(mVar);
                return Unit.f87273a;
            case 7:
                return Float.valueOf(((com.swiggy.android.dw.renderer.view.ui.view.c) obj2).getViewContext().c() * ((Float) obj).floatValue());
            case 8:
                MatchResult matchResult = (MatchResult) obj;
                matchResult.getClass();
                l lVarE = com.swiggy.android.dw.state.d.e((String) matchResult.a().get(1), (z) obj2);
                if (lVarE != null) {
                    String strA = lVarE instanceof d0 ? ((d0) lVarE).a() : lVarE.toString();
                    if (strA != null) {
                        return strA;
                    }
                }
                return matchResult.getValue();
            case 9:
                return ((HyperPaymentsServices) obj2).lambda$process$6((JSONObject) obj);
            case 10:
                ((AddressFromAnalyticsActions) obj).getClass();
                in.swiggy.address.formV2.m mVar2 = ((in.swiggy.address.formV2.actionHandler.b) obj2).f27832a;
                in.swiggy.address.formV2.analytics.b bVar = mVar2.f27868i;
                bVar.getClass();
                in.swiggy.address.formV2.analytics.b.i(bVar, "click-grant-permission-camera", "don't allow", null, 12);
                q0 q0Var = mVar2.f27866g.q;
                Boolean bool = Boolean.FALSE;
                q0Var.getClass();
                q0Var.l(null, bool);
                return Unit.f87273a;
            case 11:
                q0 q0Var2 = ((in.swiggy.address.searchLocation.service.nuxService.a) obj2).f28546l;
                Boolean bool2 = Boolean.FALSE;
                q0Var2.getClass();
                q0Var2.l(null, bool2);
                return Unit.f87273a;
            case 12:
                in.swiggy.address.searchLocation.actionHandler.a aVar = (in.swiggy.address.searchLocation.actionHandler.a) obj2;
                k kVar = (k) obj;
                kVar.getClass();
                AddressType addressType = kVar.f28597c;
                aVar.getClass();
                addressType.getClass();
                in.swiggy.address.searchLocation.c cVar2 = aVar.f28472a;
                q0 q0Var3 = cVar2.K;
                e0 e0Var = cVar2.o;
                androidx.appcompat.view.f fVar = cVar2.f28486m;
                int i3 = in.swiggy.address.searchLocation.a.f28471a[addressType.ordinal()];
                if (i3 == 1) {
                    in.swiggy.address.ui.addAddress.b bVar2 = (in.swiggy.address.ui.addAddress.b) e0Var.f87960a.getValue();
                    in.swiggy.koordinates.core.e eVar2 = (in.swiggy.koordinates.core.e) q0Var3.getValue();
                    fVar.getClass();
                    bVar2.getClass();
                    androidx.appcompat.view.f.c0(fVar, "click-address-view-all", fVar.D(bVar2, eVar2), fVar.E(), 8);
                    cVar2.f28475a.f4233a = true;
                    cVar2.Q3();
                } else if (i3 == 2) {
                    in.swiggy.address.ui.addAddress.b bVar3 = (in.swiggy.address.ui.addAddress.b) e0Var.f87960a.getValue();
                    in.swiggy.koordinates.core.e eVar3 = (in.swiggy.koordinates.core.e) q0Var3.getValue();
                    fVar.getClass();
                    bVar3.getClass();
                    androidx.appcompat.view.f.c0(fVar, "click-search-view-all", fVar.D(bVar3, eVar3), fVar.E(), 8);
                    cVar2.b.b = true;
                    cVar2.Q3();
                }
                return Unit.f87273a;
            case 13:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.h(b0Var, ((in.swiggy.android.accounts.components.data.header.i) obj2).b);
                return Unit.f87273a;
            case 14:
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                String text = ((in.swiggy.android.accounts.components.data.header.l) obj2).f29354a.getText();
                if (text == null) {
                    text = "";
                }
                y.h(b0Var2, text);
                return Unit.f87273a;
            case 15:
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                y.h(b0Var3, ((in.swiggy.android.accounts.components.data.header.k) obj2).b);
                return Unit.f87273a;
            case 16:
                b0 b0Var4 = (b0) obj;
                b0Var4.getClass();
                y.h(b0Var4, ((p) obj2).b);
                return Unit.f87273a;
            case 17:
                ObservableInt observableInt = (ObservableInt) obj2;
                if (observableInt.b == 0) {
                    observableInt.f(8);
                }
                return Unit.f87273a;
            case 18:
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj;
                d0Var.getClass();
                ((in.swiggy.android.accounts.fragmentservices.impl.f) ((in.swiggy.android.accounts.inappupdate.a) obj2).y).N(d0Var);
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                String str = (String) obj;
                str.getClass();
                in.swiggy.android.accounts.fragmentservices.impl.f fVar2 = (in.swiggy.android.accounts.fragmentservices.impl.f) ((in.swiggy.android.accounts.servicelines.responsehandler.d) obj2).f29664a;
                fVar2.getClass();
                in.swiggy.android.navigation.a aVarH = fVar2.H();
                in.swiggy.android.mvvm.services.m mVar3 = fVar2.f29601l;
                mVar3.getClass();
                Context context = mVar3.getContext();
                context.getClass();
                Intent intentI = in.swiggy.android.widget.instamart.item.kit.marker.c.i(context, aVarH.f60189j, aVarH.n, str, kotlin.collections.z.c("RATING_TYPE_INSTAMART"), "PROFILE_HISTORY");
                if (intentI != null) {
                    mVar3.C(intentI, 11);
                } else {
                    aVarH.n.getClass();
                    Intent intent = new Intent(mVar3.getContext(), (Class<?>) InstamartRatingActivity.class);
                    intent.putExtra("order_id", str);
                    intent.putExtra("rating_type", new String[]{"RATING_TYPE_INSTAMART"});
                    intent.putExtra("rate_source", "PROFILE_HISTORY");
                    mVar3.C(intent, 11);
                }
                return Unit.f87273a;
            case 20:
                com.google.android.play.core.appupdate.a aVar2 = (com.google.android.play.core.appupdate.a) obj;
                j0 j0Var = ((in.swiggy.android.apputils.appUpdate.e) obj2).f30285c;
                aVar2.getClass();
                j0Var.a(new in.swiggy.android.apputils.appUpdate.c(aVar2));
                return Unit.f87273a;
            case 21:
                in.swiggy.android.cappingsdk.periodic.data.models.d dVar = (in.swiggy.android.cappingsdk.periodic.data.models.d) obj2;
                in.swiggy.android.cappingsdk.periodic.data.models.a aVar3 = (in.swiggy.android.cappingsdk.periodic.data.models.a) obj;
                aVar3.getClass();
                return in.swiggy.android.cappingsdk.periodic.data.models.a.a(aVar3, dVar.f30978c, dVar.b, false, 1, System.currentTimeMillis(), 1);
            case 22:
                s sVar = (s) obj2;
                s sVar2 = (s) obj;
                sVar2.getClass();
                return Boolean.valueOf(sVar2 == sVar);
            case 23:
                androidx.camera.core.imagecapture.k kVar2 = (androidx.camera.core.imagecapture.k) obj2;
                Function0 function0 = (Function0) obj;
                function0.getClass();
                if (((Boolean) function0.invoke()).booleanValue()) {
                    in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) kVar2.f1367e;
                    aVar4.d(aVar4.f(9999, "explore", "click-one-benefit-tool-tip-close", "-", "-"));
                    if (((Boolean) function0.invoke()).booleanValue()) {
                        com.facebook.appevents.internal.e.P((SharedPreferences) kVar2.b, "search_facet_tool_tip_shown", Boolean.TRUE);
                    }
                }
                return Unit.f87273a;
            case 24:
                in.swiggy.android.commonapp.search.compose.result.filters.l lVar = (in.swiggy.android.commonapp.search.compose.result.filters.l) obj2;
                ((Boolean) obj).getClass();
                if (lVar.a() && (p0Var = lVar.f31546k) != null) {
                    p0Var.invoke(Boolean.valueOf(lVar.f31543h));
                }
                return Unit.f87273a;
            case 25:
                in.swiggy.android.commonapp.search.compose.result.veg.b bVar4 = (in.swiggy.android.commonapp.search.compose.result.veg.b) obj2;
                in.swiggy.android.tejas.feature.home.model.primaryfilter.h hVar2 = (in.swiggy.android.tejas.feature.home.model.primaryfilter.h) obj;
                hVar2.getClass();
                in.swiggy.android.accounts.fragmentservices.impl.e eVar4 = bVar4.f31703c;
                if (eVar4 != null && bVar4.e(eVar4)) {
                    eVar = eVar4;
                }
                if (eVar != null) {
                    bVar4.f31706f.d(hVar2.c());
                    bVar4.s(eVar);
                }
                return Unit.f87273a;
            case 26:
                RecordPermissionDialog recordPermissionDialog = (RecordPermissionDialog) obj2;
                Integer num = (Integer) obj;
                num.getClass();
                int iIntValue = num.intValue();
                if (iIntValue == 0) {
                    in.swiggy.android.commonsui.ui.fragment.f fVar3 = recordPermissionDialog.Q;
                    if (fVar3 != null) {
                        fVar3.e();
                    }
                    recordPermissionDialog.dismiss();
                } else if (iIntValue == 1) {
                    in.swiggy.android.commonsui.ui.fragment.f fVar4 = recordPermissionDialog.Q;
                    if (fVar4 != null) {
                        fVar4.c();
                    }
                    recordPermissionDialog.dismiss();
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((in.swiggy.android.widget.multisizemxn.b) obj2).invoke(obj);
                return Unit.f87273a;
            case 28:
                in.swiggy.android.accounts.fragmentservices.impl.e eVar5 = (in.swiggy.android.accounts.fragmentservices.impl.e) obj2;
                in.swiggy.android.swiggylynx.plugin.irctcplugin.c cVar3 = (in.swiggy.android.swiggylynx.plugin.irctcplugin.c) eVar5.f29600e;
                j jVar = (j) obj;
                if (Intrinsics.e(jVar, in.swiggy.android.permission.g.f62162a)) {
                    cVar3.invoke(Boolean.TRUE);
                } else if (jVar instanceof in.swiggy.android.permission.h) {
                    AppCompatActivity appCompatActivity = (AppCompatActivity) eVar5.f29598c;
                    AppType appType = (AppType) eVar5.f29599d;
                    appType.getClass();
                    eVar5.D(appCompatActivity, in.swiggy.android.commonsui.notificationpermission.b.f32307a[appType.ordinal()] == 1 ? ThemeType.INSTAMART_LIGHT : ThemeType.DEFAULT);
                } else if (jVar instanceof in.swiggy.android.permission.i) {
                    cVar3.invoke(Boolean.FALSE);
                } else if (!(jVar instanceof in.swiggy.android.permission.f)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                return Unit.f87273a;
            default:
                BaseBottomSheetDialogFragment baseBottomSheetDialogFragment = (BaseBottomSheetDialogFragment) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i4 = BaseBottomSheetDialogFragment.Y1;
                if (zBooleanValue) {
                    com.facebook.appevents.internal.e.E(baseBottomSheetDialogFragment.getContext(), baseBottomSheetDialogFragment.getView());
                }
                return Unit.f87273a;
        }
    }
}
