package in.swiggy.android.referral;

import android.content.SharedPreferences;
import android.net.Uri;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.illustration.Action;
import in.swiggy.android.composer.feature.referral.data.ReferralCtaType;
import in.swiggy.android.composer.feature.referral.data.ReferralState;
import in.swiggy.android.composer.feature.referral.data.a1;
import in.swiggy.android.composer.feature.referral.data.d1;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.composer.feature.referral.data.o0;
import in.swiggy.android.composer.feature.referral.data.w0;
import in.swiggy.android.composer.feature.referral.data.x0;
import in.swiggy.android.referral.faq.ReferralFaqModel;
import in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.ContactSyncReferralData;
import in.swiggy.android.tejas.commons.feature.referral.model.Cta;
import in.swiggy.android.tejas.commons.feature.referral.model.ErrorContactSyncWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.FaqContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.HighlightedDescription;
import in.swiggy.android.tejas.commons.feature.referral.model.InviteType1ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.InviteType2ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.InviteType3ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.Items;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralListModel;
import in.swiggy.android.tejas.commons.feature.referral.model.Referrals;
import in.swiggy.android.tejas.commons.feature.referral.model.Search;
import in.swiggy.android.tejas.commons.feature.referral.model.SecondaryCta;
import in.swiggy.android.tejas.commons.feature.referral.model.SwiggyMoneyContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.Tab;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a0 extends ViewModel implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b f62568a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.referral.repository.b f62569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.referral.repository.a f62570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.referral.b f62571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.f f62572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h1 f62573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f62574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f62575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f62576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SharedPreferences f62577k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public t f62578l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public IFeatureFlags f62579m;
    public ArrayList n;
    public final MutableLiveData o;
    public boolean p;
    public boolean q;
    public String r;
    public final Lazy s;
    public final MutableLiveData t;
    public final h1 u;
    public ContactPermissionState v;
    public ReferralFaqModel w;

    public a0(in.swiggy.android.tejas.feature.referral.repository.b bVar, in.swiggy.android.tejas.feature.referral.repository.a aVar, in.swiggy.android.tejas.feature.referral.b bVar2, in.swiggy.android.mvvm.services.f fVar, in.swiggy.android.commoninterfaces.d dVar) {
        dVar.getClass();
        this.f62568a = new in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b();
        this.b = new o(dVar);
        this.f62569c = bVar;
        this.f62570d = aVar;
        this.f62571e = bVar2;
        this.f62572f = fVar;
        this.f62573g = androidx.compose.runtime.t.p(in.swiggy.android.composer.feature.referral.data.d.f38179a);
        this.f62574h = EmptyList.f87280a;
        this.n = new ArrayList();
        MutableLiveData mutableLiveData = new MutableLiveData(in.swiggy.android.composer.feature.referral.data.r.f38278a);
        this.o = mutableLiveData;
        this.q = true;
        this.r = "";
        this.s = LazyKt.lazy(new x(this, 0));
        this.t = mutableLiveData;
        this.u = androidx.compose.runtime.t.p(Boolean.FALSE);
        this.v = ContactPermissionState.NOT_REQUESTED;
    }

    public static void v4(a0 a0Var, boolean z, int i2) {
        String type = a0Var.v.getType();
        Uri uri = Uri.parse(a0Var.r);
        uri.getClass();
        if ((i2 & 4) != 0) {
            z = true;
        }
        a0Var.getClass();
        type.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        Set<String> set = queryParameterNames;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(set, 10));
        for (String str : set) {
            linkedHashMap.put(str, uri.getQueryParameter(str));
            arrayList.add(Unit.f87273a);
        }
        if (z) {
            a0Var.o.postValue(in.swiggy.android.composer.feature.referral.data.r.f38278a);
        }
        kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(new kotlinx.coroutines.flow.n(a0Var.f62569c.b(new in.swiggy.android.tejas.feature.referral.model.d(type, linkedHashMap)), new ReferralViewModel$makeApiCall$1(a0Var, null), 1), new ReferralViewModel$makeApiCall$2(a0Var, null), 3), ViewModelKt.getViewModelScope(a0Var));
    }

    public static ArrayList z4(List list) {
        list.getClass();
        List<HighlightedDescription> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (HighlightedDescription highlightedDescription : list2) {
            String text = highlightedDescription.getText();
            if (text == null) {
                text = "";
            }
            Boolean boolIsHighlighted = highlightedDescription.isHighlighted();
            arrayList.add(new in.swiggy.android.composer.feature.referral.data.n(text, boolIsHighlighted != null ? boolIsHighlighted.booleanValue() : false));
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    public final List A4(List list) {
        ?? arrayList;
        if (list != null) {
            List<ReferralListModel> list2 = list;
            arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            for (ReferralListModel referralListModel : list2) {
                String title = referralListModel.getTitle();
                String str = "";
                if (title == null) {
                    title = "";
                }
                String subTitle = referralListModel.getSubTitle();
                if (subTitle == null) {
                    subTitle = "";
                }
                String ctaText = referralListModel.getCtaText();
                if (ctaText == null) {
                    ctaText = "";
                }
                String state = referralListModel.getState();
                if (state == null) {
                    state = "";
                }
                String incentiveId = referralListModel.getIncentiveId();
                if (incentiveId != null) {
                    str = incentiveId;
                }
                String str2 = state;
                String str3 = str;
                arrayList.add(new in.swiggy.android.composer.feature.referral.data.e0(title, subTitle, ctaText, str2, str3, new k(3, this, referralListModel)));
            }
        } else {
            arrayList = EmptyList.f87280a;
        }
        this.f62574h = arrayList;
        return arrayList;
    }

    public final w0 B4(Referrals referrals) {
        String title = referrals.getTitle();
        if (title == null) {
            title = "";
        }
        String subTitle = referrals.getSubTitle();
        if (subTitle == null) {
            subTitle = "";
        }
        String link = referrals.getLink();
        if (link == null) {
            link = "";
        }
        Integer pageSize = referrals.getPageSize();
        int iIntValue = pageSize != null ? pageSize.intValue() : 0;
        String expandCTA = referrals.getExpandCTA();
        String str = expandCTA != null ? expandCTA : "";
        List listA4 = A4(referrals.getReferralList());
        w0 w0Var = new w0(title, subTitle, link, iIntValue, str, listA4, new in.swiggy.android.pnrscan_kit.l(7));
        this.f62574h = listA4;
        return w0Var;
    }

    public e1 C4(Tab tab) {
        List<ReferralListModel> referralList;
        Integer pageSize;
        Search search;
        Search search2;
        List listA4 = null;
        String type = tab != null ? tab.getType() : null;
        String title = tab != null ? tab.getTitle() : null;
        x0 x0Var = new x0((tab == null || (search2 = tab.getSearch()) == null) ? null : Boolean.valueOf(search2.getSearchBar()), (tab == null || (search = tab.getSearch()) == null) ? null : search.getPlaceholder());
        String cta = tab != null ? tab.getCta() : null;
        String clickedCta = tab != null ? tab.getClickedCta() : null;
        String link = tab != null ? tab.getLink() : null;
        String expandData = tab != null ? tab.getExpandData() : null;
        int iIntValue = (tab == null || (pageSize = tab.getPageSize()) == null) ? 0 : pageSize.intValue();
        String subtitle = tab != null ? tab.getSubtitle() : null;
        ArrayList arrayList = this.b.f62637d;
        if (tab != null && (referralList = tab.getReferralList()) != null) {
            listA4 = A4(referralList);
        }
        return new e1(type, title, x0Var, cta, clickedCta, link, expandData, iIntValue, subtitle, null, this.f62573g, arrayList, listA4, new w(this, 2), new w(this, 3), new w(this, 4), new w(this, 5), new z(this, 0), new in.swiggy.android.compose.search.screen.m(27));
    }

    public final void D4() {
        ((w2) this.f62573g).setValue(new in.swiggy.android.composer.feature.referral.data.c(new in.swiggy.android.composer.feature.referral.data.l(R3().getString(in.swiggy.android.composer.d.all_of_your_contacts_are_using_swiggy), R3().getString(in.swiggy.android.composer.d.share_in_a_group_txt), R3().getString(in.swiggy.android.composer.d.share_txt))));
    }

    public void E4(List list) {
        String str;
        String str2;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Tab) it.next()).getCta());
            }
            str = (String) CollectionsKt.firstOrNull(arrayList);
        } else {
            str = null;
        }
        if (list != null) {
            List list3 = list;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list3, 10));
            Iterator it2 = list3.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Tab) it2.next()).getClickedCta());
            }
            str2 = (String) CollectionsKt.firstOrNull(arrayList2);
        } else {
            str2 = null;
        }
        SharedPreferences sharedPreferences = this.f62577k;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        Set<String> set = EmptySet.f87282a;
        Set<String> stringSet = sharedPreferences.getStringSet("invited_data", set);
        if (stringSet != null) {
            set = stringSet;
        }
        List list4 = this.b.f62636c;
        if (list4 != null) {
            List<in.swiggy.android.composer.feature.referral.data.b> list5 = list4;
            ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(list5, 10));
            for (in.swiggy.android.composer.feature.referral.data.b bVar : list5) {
                bVar.f38147d = set.contains(bVar.b) ? str2 : str;
                bVar.f38149f = str2;
                arrayList3.add(Unit.f87273a);
            }
        }
    }

    public void J3(InviteType1ContactSynWidget inviteType1ContactSynWidget) {
        in.swiggy.android.composer.feature.referral.data.p pVar;
        a1 a1Var;
        ArrayList arrayList = this.n;
        ArrayList arrayListZ4 = z4(inviteType1ContactSynWidget.getTitle());
        in.swiggy.android.commons.utils.contextservice.c cVarQ3 = Q3();
        String strA = ((in.swiggy.android.commons.utils.contextservice.b) cVarQ3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarQ3).r(), inviteType1ContactSynWidget.getImageId());
        Cta cta = inviteType1ContactSynWidget.getCta();
        if (cta != null) {
            pVar = new in.swiggy.android.composer.feature.referral.data.p(cta.getTitle(), new x(this, 12), new x(this, 13), new x(this, 14), cta.getType(), cta.getLink());
        } else {
            pVar = null;
        }
        SecondaryCta secondaryCta = inviteType1ContactSynWidget.getSecondaryCta();
        if (secondaryCta != null) {
            a1Var = new a1(z4(secondaryCta.getTitle()), null, null, new x(this, 15), new x(this, 16), new x(this, 17), new x(this, 18), secondaryCta.getType(), secondaryCta.getLink(), 6);
        } else {
            a1Var = null;
        }
        Referrals remind = inviteType1ContactSynWidget.getRemind();
        arrayList.add(new in.swiggy.android.composer.feature.referral.data.b0(arrayListZ4, strA, pVar, a1Var, remind != null ? B4(remind) : null, null, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void K3(InviteType2ContactSynWidget inviteType2ContactSynWidget, String str) {
        Tab tab;
        Integer pageSize;
        str.getClass();
        List<Tab> tabs = inviteType2ContactSynWidget.getTabs();
        int iIntValue = (tabs == null || (tab = (Tab) CollectionsKt.firstOrNull(tabs)) == null || (pageSize = tab.getPageSize()) == null) ? 0 : pageSize.intValue();
        E4(inviteType2ContactSynWidget.getTabs());
        o oVar = this.b;
        oVar.getClass();
        oVar.f62641h = str;
        oVar.f62642i = iIntValue;
        ArrayList arrayList = this.n;
        ArrayList arrayListZ4 = z4(inviteType2ContactSynWidget.getTitle());
        in.swiggy.android.commons.utils.contextservice.c cVarQ3 = Q3();
        String strA = ((in.swiggy.android.commons.utils.contextservice.b) cVarQ3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarQ3).r(), inviteType2ContactSynWidget.getImageId());
        SecondaryCta secondaryCta = inviteType2ContactSynWidget.getSecondaryCta();
        Object objC4 = null;
        a1 a1Var = secondaryCta != null ? new a1(z4(secondaryCta.getTitle()), new x(this, 1), new x(this, 2), null, null, null, null, secondaryCta.getType(), secondaryCta.getLink(), 120) : null;
        List<Tab> tabs2 = inviteType2ContactSynWidget.getTabs();
        if (tabs2 != null) {
            for (Object obj : tabs2) {
                if (Intrinsics.e(((Tab) obj).getType(), "CONTACTS_LIST")) {
                    objC4 = obj;
                    break;
                }
            }
            objC4 = C4((Tab) objC4);
        }
        arrayList.add(new in.swiggy.android.composer.feature.referral.data.c0(arrayListZ4, strA, a1Var, objC4, new x(this, 3), new x(this, 4), null, 292));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void L3(InviteType3ContactSynWidget inviteType3ContactSynWidget, String str) {
        e1 e1VarC4;
        Object next;
        Tab tab;
        Integer pageSize;
        str.getClass();
        List<Tab> tabs = inviteType3ContactSynWidget.getTabs();
        int iIntValue = (tabs == null || (tab = (Tab) CollectionsKt.firstOrNull(tabs)) == null || (pageSize = tab.getPageSize()) == null) ? 0 : pageSize.intValue();
        E4(inviteType3ContactSynWidget.getTabs());
        o oVar = this.b;
        oVar.getClass();
        oVar.f62641h = str;
        oVar.f62642i = iIntValue;
        ArrayList arrayList = this.n;
        ArrayList arrayListZ4 = z4(inviteType3ContactSynWidget.getTitle());
        in.swiggy.android.commons.utils.contextservice.c cVarQ3 = Q3();
        String strA = ((in.swiggy.android.commons.utils.contextservice.b) cVarQ3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarQ3).r(), inviteType3ContactSynWidget.getImageId());
        SecondaryCta secondaryCta = inviteType3ContactSynWidget.getSecondaryCta();
        Object objC4 = null;
        a1 a1Var = secondaryCta != null ? new a1(z4(secondaryCta.getTitle()), new x(this, 5), new x(this, 6), null, null, null, null, secondaryCta.getType(), secondaryCta.getLink(), 120) : null;
        List<Tab> tabs2 = inviteType3ContactSynWidget.getTabs();
        if (tabs2 != null) {
            Iterator<T> it = tabs2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Tab) next).getType(), "CONTACTS_LIST"));
            e1VarC4 = C4((Tab) next);
        } else {
            e1VarC4 = null;
        }
        List<Tab> tabs3 = inviteType3ContactSynWidget.getTabs();
        if (tabs3 != null) {
            for (Object obj : tabs3) {
                if (Intrinsics.e(((Tab) obj).getType(), "REMINDER_LIST")) {
                    objC4 = obj;
                    break;
                }
            }
            objC4 = C4((Tab) objC4);
        }
        arrayList.add(new in.swiggy.android.composer.feature.referral.data.d0(arrayListZ4, strA, a1Var, e1VarC4, objC4, new x(this, 7), new x(this, 8)));
    }

    public final void M3(ErrorContactSyncWidget errorContactSyncWidget) {
        ArrayList arrayList = this.n;
        String title = errorContactSyncWidget.getTitle();
        String subtitle = errorContactSyncWidget.getSubtitle();
        String imageId = errorContactSyncWidget.getImageId();
        Cta cta = errorContactSyncWidget.getCta();
        String title2 = cta != null ? cta.getTitle() : null;
        Cta cta2 = errorContactSyncWidget.getCta();
        arrayList.add(new in.swiggy.android.composer.feature.referral.data.v(title, subtitle, imageId, new in.swiggy.android.composer.feature.referral.data.k(title2, cta2 != null ? cta2.getLink() : null, new x(this, 19), ReferralCtaType.DEEPLINK, 10), new k(1, this, errorContactSyncWidget)));
    }

    public void N3(FaqContactSynWidget faqContactSynWidget) {
        ArrayList arrayList = new ArrayList();
        List<Items> itemList = faqContactSynWidget.getItemList();
        if (itemList != null) {
            for (Items items : itemList) {
                String title = items.getTitle();
                if (title == null) {
                    title = "";
                }
                String description = items.getDescription();
                if (description == null) {
                    description = "";
                }
                arrayList.add(new in.swiggy.android.composer.feature.referral.data.m(title, description, new k(2, this, items)));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = this.n;
        String heading = faqContactSynWidget.getHeading();
        arrayList2.add(new in.swiggy.android.composer.feature.referral.data.w(heading != null ? heading : "", arrayList, new x(this, 9)));
    }

    public void O3(MastheadContactSynWidget mastheadContactSynWidget) {
        Iterator it = this.n.iterator();
        ReferralState referralState = null;
        while (it.hasNext()) {
            if (it.next() instanceof in.swiggy.android.composer.feature.referral.data.v) {
                referralState = ReferralState.DISABLED;
            }
        }
        ArrayList arrayList = this.n;
        if (referralState == null) {
            referralState = ReferralState.ENABLED;
        }
        arrayList.add(0, new in.swiggy.android.composer.feature.referral.data.g0(referralState, mastheadContactSynWidget.getExpandedImageId(), mastheadContactSynWidget.getCollapsedImageId(), mastheadContactSynWidget.isExpandable(), mastheadContactSynWidget.getState(), mastheadContactSynWidget.getCollapsedAspectRatio(), mastheadContactSynWidget.getExpandedAspectRatio(), new w(this, 0), new w(this, 1)));
    }

    public final void P3(SwiggyMoneyContactSynWidget swiggyMoneyContactSynWidget) {
        ArrayList arrayList = this.n;
        String balance = swiggyMoneyContactSynWidget.getBalance();
        String str = balance == null ? "" : balance;
        String title = swiggyMoneyContactSynWidget.getTitle();
        String str2 = title == null ? "" : title;
        String subtitle = swiggyMoneyContactSynWidget.getSubtitle();
        String str3 = subtitle == null ? "" : subtitle;
        ArrayList arrayList2 = new ArrayList();
        int successfulReferrals = swiggyMoneyContactSynWidget.getSuccessfulReferrals();
        int totalReferrals = swiggyMoneyContactSynWidget.getTotalReferrals();
        Cta cta = swiggyMoneyContactSynWidget.getCta();
        arrayList.add(new o0(str, str2, str3, arrayList2, cta != null ? new in.swiggy.android.composer.feature.referral.data.k(cta.getTitle(), cta.getLink(), new v(this, swiggyMoneyContactSynWidget, 0), ReferralCtaType.DEEPLINK, 2) : null, successfulReferrals, totalReferrals, new v(this, swiggyMoneyContactSynWidget, 1)));
    }

    public final in.swiggy.android.commons.utils.contextservice.c Q3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f62575i;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k R3() {
        in.swiggy.android.mvvm.services.k kVar = this.f62576j;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("iResourcesService");
        throw null;
    }

    public final MutableLiveData S3() {
        return this.t;
    }

    public final String T3() {
        return (String) this.s.getF87262a();
    }

    public final void U3(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "click-contact-list-cta", "", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    public final void V3(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarQ = aVar2.q("referral-landing", "impression-contact-list-cta", "-", "-", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarQ);
    }

    public final void W3(in.swiggy.android.tejas.commons.error.s sVar) {
        final in.swiggy.android.logging.error.a aVar;
        final String string;
        final String string2;
        int i2;
        Function0 function0;
        final String string3;
        final String string4;
        int i3;
        Function0 function1;
        String str;
        int i4;
        String str2;
        String str3;
        int i5;
        in.swiggy.android.commonsui.view.illustration.m mVar;
        final String str4;
        final String str5;
        final HashMap map = new HashMap();
        String strT3 = T3();
        if (strT3 != null) {
        }
        final ReferralViewModel$handleFailure$2 referralViewModel$handleFailure$2 = new ReferralViewModel$handleFailure$2(0, this, a0.class, "makeApiCall", "makeApiCall(Ljava/lang/String;Landroid/net/Uri;Z)V", 0);
        Function0 function2 = null;
        final in.swiggy.android.logging.error.a aVar2 = new in.swiggy.android.logging.error.a("referral-landing", "-", null);
        final in.swiggy.android.mvvm.services.f fVar = this.f62572f;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) fVar.f57922a;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (sVar instanceof in.swiggy.android.tejas.commons.error.g) {
            String string5 = kVar.getString(in.swiggy.android.commonsui.ui.n.we_are_taking_a_tiny_break);
            String string6 = kVar.getString(in.swiggy.android.commonsui.ui.n.our_server_needs_some_time);
            i4 = in.swiggy.android.viewmodelfactoryutils.h.error_internal;
            str2 = string6;
            str = string5;
            str3 = "internal-server-error";
        } else if (sVar instanceof in.swiggy.android.tejas.commons.error.o) {
            String string7 = ((SharedPreferences) fVar.b).getString("error_messages_v2", null);
            if (string7 == null) {
                string7 = "";
            }
            String strT = com.facebook.appevents.j.T(string7, "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}");
            in.swiggy.android.commonsui.view.illustration.n nVarA = ((in.swiggy.android.commonsui.view.illustration.o) fVar.f57924d).a(in.swiggy.android.tejas.r.ERROR_CODE_THROTTLE, strT != null ? strT : "{\"templates\":[{\"key\":\"LOS\",\"title\":\"\",\"message\":\"Log in to continue shopping with a more personalised experience\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":[{\"title\":\"Login with phone number\",\"action\":\"lpn\"}]},{\"key\":\"LI_TIMEOUT_SHOW_RETRY\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]},{\"key\":\"LI_TIMEOUT\",\"title\":\"We'll be back in a minute!\",\"message\":\"The app is experiencing high traffic right now, please check back in a moment.\",\"creative_id\":\"throttle\",\"action_ctas\":null},{\"key\":\"LI_TIMEOUT_INSTAMART\",\"title\":\"We will be right back\",\"message\":\"We are experiencing unusually high traffic right now. Please check back in a moment\",\"creative_id\":\"Error%20state/Error%20State%20Timeout.png\",\"action_ctas\":null},{\"key\":\"LI_NO_ITEMS\",\"title\":\"Sorry, no items available\",\"message\":\"Please try again after sometime\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":null},{\"key\":\"LI_SMTHNG_WRNG\",\"title\":\"Something went wrong\",\"message\":\"Our best minds are on this, please refresh or come back later\",\"creative_id\":\"Error%20state/Out%20of%20service.png\",\"action_ctas\":[{\"title\":\"Refresh\",\"action\":\"rf\"}]}],\"errorMessages\":[{\"codes\":[429],\"messages\":[{\"context\":\"listing\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null},{\"context\":\"common\",\"logged_in_template\":\"LI_TIMEOUT_SHOW_RETRY\",\"logged_out_template\":null},{\"context\":\"cart\",\"logged_in_template\":\"LI_TIMEOUT\",\"logged_out_template\":null}]},{\"codes\":[429,403,400,401,422],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_TIMEOUT_INSTAMART\",\"logged_out_template\":\"LOS\"}]},{\"codes\":[91,-2],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_NO_ITEMS\",\"logged_out_template\":null}]},{\"codes\":[-1,500,501,502,503,504,505,408],\"messages\":[{\"context\":\"instamartScreen\",\"logged_in_template\":\"LI_SMTHNG_WRNG\",\"logged_out_template\":null}]}]}", in.swiggy.android.constants.e.a("screenName"));
            if (nVarA == null || (mVar = nVarA.f32856a) == null) {
                mVar = in.swiggy.android.constants.e.f39053a;
            }
            String str6 = mVar.b;
            String string8 = mVar.f32853c;
            String string9 = androidx.transition.o.A(str6) ? mVar.b : kVar.getString(in.swiggy.android.commonsui.ui.n.we_are_taking_a_tiny_break);
            if (!androidx.transition.o.A(string8)) {
                string8 = kVar.getString(in.swiggy.android.commonsui.ui.n.our_server_needs_some_time);
            }
            int i6 = in.swiggy.android.viewmodelfactoryutils.h.error_internal;
            List list = mVar.f32855e;
            boolean z = false;
            if (list != null) {
                List list2 = list;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.android.commonsui.view.illustration.c) it.next()).b, Action.REFRESH_PAGE.getKey())) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            ref$ObjectRef.f87429a = z ? kVar.getString(g.retry) : null;
            if (z) {
                final int i7 = 0;
                str4 = string9;
                str5 = string8;
                function2 = new Function0() { // from class: in.swiggy.android.referral.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() throws JSONException {
                        int i8 = i7;
                        Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                        Function0 function3 = referralViewModel$handleFailure$2;
                        switch (i8) {
                            case 0:
                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                fVar.k(map, str4, str5, (String) ref$ObjectRef2.f87429a, "throttle-error", aVar2);
                                break;
                            case 1:
                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                fVar.k(map, str4, str5, (String) ref$ObjectRef2.f87429a, "service-error", aVar2);
                                break;
                            case 2:
                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                fVar.k(map, str4, str5, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar2);
                                break;
                            case 3:
                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                fVar.k(map, str4, str5, (String) ref$ObjectRef2.f87429a, "internet-error", aVar2);
                                break;
                            case 4:
                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                fVar.k(map, str4, str5, (String) ref$ObjectRef2.f87429a, "internet-error", aVar2);
                                break;
                            default:
                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                fVar.k(map, str4, str5, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar2);
                                break;
                        }
                        return Unit.f87273a;
                    }
                };
            } else {
                str4 = string9;
                str5 = string8;
            }
            str3 = "throttle-error";
            str = str4;
            str2 = str5;
            i4 = i6;
        } else {
            if (!(sVar instanceof in.swiggy.android.tejas.commons.error.b)) {
                if (sVar instanceof in.swiggy.android.tejas.commons.error.j) {
                    String string10 = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.no_results_found_listing_title);
                    String string11 = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.no_results_found_listing_message);
                    i5 = in.swiggy.android.viewmodelfactoryutils.h.error_new_location;
                    ref$ObjectRef.f87429a = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.change_address);
                    str3 = "click-location-unserviceable-retry";
                    str = string10;
                    str2 = string11;
                } else {
                    if (sVar instanceof in.swiggy.android.tejas.commons.error.c) {
                        final String string12 = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_title);
                        final String strB = ((in.swiggy.android.tejas.commons.error.c) sVar).b();
                        i2 = in.swiggy.android.commonsui.ui.h.error_descriptive;
                        ref$ObjectRef.f87429a = kVar.getString(g.retry);
                        final int i8 = 1;
                        aVar = aVar2;
                        function2 = new Function0() { // from class: in.swiggy.android.referral.b
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() throws JSONException {
                                int i9 = i8;
                                Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                                Function0 function3 = referralViewModel$handleFailure$2;
                                switch (i9) {
                                    case 0:
                                        ((ReferralViewModel$handleFailure$2) function3).invoke();
                                        fVar.k(map, string12, strB, (String) ref$ObjectRef2.f87429a, "throttle-error", aVar);
                                        break;
                                    case 1:
                                        ((ReferralViewModel$handleFailure$2) function3).invoke();
                                        fVar.k(map, string12, strB, (String) ref$ObjectRef2.f87429a, "service-error", aVar);
                                        break;
                                    case 2:
                                        ((ReferralViewModel$handleFailure$2) function3).invoke();
                                        fVar.k(map, string12, strB, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar);
                                        break;
                                    case 3:
                                        ((ReferralViewModel$handleFailure$2) function3).invoke();
                                        fVar.k(map, string12, strB, (String) ref$ObjectRef2.f87429a, "internet-error", aVar);
                                        break;
                                    case 4:
                                        ((ReferralViewModel$handleFailure$2) function3).invoke();
                                        fVar.k(map, string12, strB, (String) ref$ObjectRef2.f87429a, "internet-error", aVar);
                                        break;
                                    default:
                                        ((ReferralViewModel$handleFailure$2) function3).invoke();
                                        fVar.k(map, string12, strB, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar);
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        str3 = "service-error";
                        str = string12;
                        str2 = strB;
                    } else {
                        boolean z2 = sVar instanceof in.swiggy.android.tejas.commons.error.q;
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) fVar.f57923c;
                        if (!z2) {
                            aVar = aVar2;
                            if (((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
                                string = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_title);
                                string2 = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_message);
                                i2 = in.swiggy.android.viewmodelfactoryutils.h.error_generic;
                                ref$ObjectRef.f87429a = kVar.getString(g.retry);
                                final int i9 = 5;
                                function0 = new Function0() { // from class: in.swiggy.android.referral.b
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() throws JSONException {
                                        int i10 = i9;
                                        Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                                        Function0 function3 = referralViewModel$handleFailure$2;
                                        switch (i10) {
                                            case 0:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "throttle-error", aVar);
                                                break;
                                            case 1:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "service-error", aVar);
                                                break;
                                            case 2:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar);
                                                break;
                                            case 3:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "internet-error", aVar);
                                                break;
                                            case 4:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "internet-error", aVar);
                                                break;
                                            default:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                function2 = function0;
                                str2 = string2;
                                str3 = "miscellaneous_error";
                                str = string;
                            } else {
                                string3 = kVar.getString(g.connection_error_title);
                                string4 = kVar.getString(g.network_not_available_message);
                                i3 = in.swiggy.android.commonsui.ui.h.error_descriptive;
                                ref$ObjectRef.f87429a = kVar.getString(g.retry);
                                final int i10 = 4;
                                function1 = new Function0() { // from class: in.swiggy.android.referral.b
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() throws JSONException {
                                        int i11 = i10;
                                        Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                                        Function0 function3 = referralViewModel$handleFailure$2;
                                        switch (i11) {
                                            case 0:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "throttle-error", aVar);
                                                break;
                                            case 1:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "service-error", aVar);
                                                break;
                                            case 2:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar);
                                                break;
                                            case 3:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "internet-error", aVar);
                                                break;
                                            case 4:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "internet-error", aVar);
                                                break;
                                            default:
                                                ((ReferralViewModel$handleFailure$2) function3).invoke();
                                                fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar);
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                int i11 = i3;
                                str = string3;
                                i4 = i11;
                                function2 = function1;
                                str2 = string4;
                                str3 = "internet-error";
                            }
                        } else if (((in.swiggy.android.commons.utils.contextservice.b) cVar).J()) {
                            string = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_title);
                            string2 = kVar.getString(in.swiggy.android.commonsui.ui.n.misc_error_message);
                            i2 = in.swiggy.android.viewmodelfactoryutils.h.error_generic;
                            ref$ObjectRef.f87429a = kVar.getString(g.retry);
                            final int i12 = 2;
                            aVar = aVar2;
                            function0 = new Function0() { // from class: in.swiggy.android.referral.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() throws JSONException {
                                    int i13 = i12;
                                    Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                                    Function0 function3 = referralViewModel$handleFailure$2;
                                    switch (i13) {
                                        case 0:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "throttle-error", aVar);
                                            break;
                                        case 1:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "service-error", aVar);
                                            break;
                                        case 2:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar);
                                            break;
                                        case 3:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "internet-error", aVar);
                                            break;
                                        case 4:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "internet-error", aVar);
                                            break;
                                        default:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string, string2, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            function2 = function0;
                            str2 = string2;
                            str3 = "miscellaneous_error";
                            str = string;
                        } else {
                            aVar = aVar2;
                            string3 = kVar.getString(g.connection_error_title);
                            string4 = kVar.getString(g.network_not_available_message);
                            i3 = in.swiggy.android.commonsui.ui.h.error_descriptive;
                            ref$ObjectRef.f87429a = kVar.getString(g.retry);
                            final int i13 = 3;
                            function1 = new Function0() { // from class: in.swiggy.android.referral.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() throws JSONException {
                                    int i14 = i13;
                                    Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                                    Function0 function3 = referralViewModel$handleFailure$2;
                                    switch (i14) {
                                        case 0:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "throttle-error", aVar);
                                            break;
                                        case 1:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "service-error", aVar);
                                            break;
                                        case 2:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar);
                                            break;
                                        case 3:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "internet-error", aVar);
                                            break;
                                        case 4:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "internet-error", aVar);
                                            break;
                                        default:
                                            ((ReferralViewModel$handleFailure$2) function3).invoke();
                                            fVar.k(map, string3, string4, (String) ref$ObjectRef2.f87429a, "miscellaneous_error", aVar);
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            int i14 = i3;
                            str = string3;
                            i4 = i14;
                            function2 = function1;
                            str2 = string4;
                            str3 = "internet-error";
                        }
                    }
                    i4 = i2;
                }
                if (str != null && str.length() != 0) {
                    in.swiggy.android.logging.error.b.e((in.swiggy.android.analytics.interfaces.a) fVar.f57925e, str, str2, str3, aVar, null, null, 96);
                }
                String str7 = (String) ref$ObjectRef.f87429a;
                d1 d1Var = new d1();
                d1Var.f38187a = str;
                d1Var.b = str2;
                d1Var.f38188c = i4;
                d1Var.f38189d = str3;
                d1Var.f38190e = str7;
                d1Var.f38191f = function2;
                this.o.postValue(new in.swiggy.android.composer.feature.referral.data.q(d1Var));
            }
            in.swiggy.android.tejas.commons.error.b bVar = (in.swiggy.android.tejas.commons.error.b) sVar;
            String strB2 = bVar.b();
            String string13 = (strB2 == null || strB2.length() == 0) ? kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.blackzone_title) : bVar.b();
            String strA = bVar.a();
            String string14 = (strA == null || strA.length() == 0) ? kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.blackzone_message) : bVar.a();
            i5 = in.swiggy.android.viewmodelfactoryutils.h.error_black_zone;
            ref$ObjectRef.f87429a = kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.tooltip_change_location_cta);
            str3 = "click-location-black-zone-retry";
            str2 = string14;
            str = string13;
            i4 = i5;
        }
        aVar = aVar2;
        if (str != null) {
            in.swiggy.android.logging.error.b.e((in.swiggy.android.analytics.interfaces.a) fVar.f57925e, str, str2, str3, aVar, null, null, 96);
        }
        String str8 = (String) ref$ObjectRef.f87429a;
        d1 d1Var2 = new d1();
        d1Var2.f38187a = str;
        d1Var2.b = str2;
        d1Var2.f38188c = i4;
        d1Var2.f38189d = str3;
        d1Var2.f38190e = str8;
        d1Var2.f38191f = function2;
        this.o.postValue(new in.swiggy.android.composer.feature.referral.data.q(d1Var2));
    }

    public final void X3() {
        in.swiggy.android.analytics.gtm.c cVarT;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarT = aVar2.t("referral-landing", "click-faq-button", "-", 9999)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarT);
    }

    public final void Y3() {
        in.swiggy.android.analytics.gtm.c cVarG;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarG = aVar2.g("referral-landing", "impression-faq-button", "-", "-")) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarG);
    }

    public final void Z3(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "click-find-friend", "", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    public final void a4(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarQ = aVar2.q("referral-landing", "impression-find-friend", "-", "-", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarQ);
    }

    public final void b4(String str, String str2) {
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        String strB = in.swiggy.android.searchutils.c.b("{}", "flow_type", str);
        if (str2 == null) {
            str2 = "";
        }
        String strD = in.swiggy.android.searchutils.c.d(strB, "image_id", str2);
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "click-masthead", "", strD)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    public final void c4(String str, String str2) {
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        String strB = in.swiggy.android.searchutils.c.b("{}", "flow_type", str);
        if (str2 == null) {
            str2 = "";
        }
        String strD = in.swiggy.android.searchutils.c.d(strB, "image_id", str2);
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarQ = aVar2.q("referral-landing", "impression-masthead", "-", "-", strD)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarQ);
    }

    public final void d4(String str) {
        in.swiggy.android.analytics.gtm.c cVarG;
        in.swiggy.android.analytics.interfaces.a aVar;
        str.getClass();
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarG = aVar2.g("referral-landing", "click-referral-button", str, "-")) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarG);
    }

    public final void e4(String str) {
        in.swiggy.android.analytics.gtm.c cVarG;
        in.swiggy.android.analytics.interfaces.a aVar;
        str.getClass();
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarG = aVar2.g("referral-landing", "impression-referral-button", str, "-")) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarG);
    }

    public final void f4(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "click-button-referral-card", "-", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    public final void g4(String str, String str2) {
        String str3;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        str.getClass();
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        str.getClass();
        if (str2 == null) {
            str2 = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str2);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str3 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str3 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, str, "click-remind-friend-tab", "", str3)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    @Override // in.swiggy.android.referral.d
    public final void h0(in.swiggy.android.tejas.feature.referral.model.b bVar, List list, Function0 function0, Function0 function1, boolean z, Function1 function2) {
        list.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
        this.b.h0(bVar, list, function0, function1, z, function2);
    }

    public final void h4(String str, String str2) {
        String str3;
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar;
        str.getClass();
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        str.getClass();
        if (str2 == null) {
            str2 = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str2);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str3 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str3 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarQ = aVar2.q(str, "impression-remind-friend-tab", "-", "-", str3)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarQ);
    }

    public final void i4(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        str.getClass();
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put(PaymentConstants.URL, str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "-", "-", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.p(cVarF);
    }

    public final void j4(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "click-search-bar", "", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    public final void k4(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarQ = aVar2.q("referral-landing", "impression-search-bar", "-", "-", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarQ);
    }

    public final void l4(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "click-share-link", "", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    public final void m4(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarQ = aVar2.q("referral-landing", "impression-share-link", "-", "-", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarQ);
    }

    public final void n4(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "click-group-link-share", "", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    public final void o4(String str) {
        String str2;
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar;
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (str == null) {
            str = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarQ = aVar2.q("referral-landing", "impression-group-link-share", "-", "-", str2)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarQ);
    }

    public void p4(in.swiggy.android.tejas.h hVar) {
        hVar.getClass();
        this.n = new ArrayList();
        ContactSyncReferralData contactSyncReferralData = (ContactSyncReferralData) ((in.swiggy.android.tejas.commons.api.models.a) hVar.c()).getData();
        if (contactSyncReferralData == null) {
            W3(null);
            return;
        }
        for (ContactSynWidget contactSynWidget : contactSyncReferralData.getContactSynWidgetList()) {
            if (contactSynWidget instanceof MastheadContactSynWidget) {
                O3((MastheadContactSynWidget) contactSynWidget);
            } else if (contactSynWidget instanceof SwiggyMoneyContactSynWidget) {
                P3((SwiggyMoneyContactSynWidget) contactSynWidget);
            } else if (contactSynWidget instanceof InviteType1ContactSynWidget) {
                J3((InviteType1ContactSynWidget) contactSynWidget);
            } else if (contactSynWidget instanceof InviteType2ContactSynWidget) {
                K3((InviteType2ContactSynWidget) contactSynWidget, contactSyncReferralData.getCampaignId());
            } else if (contactSynWidget instanceof InviteType3ContactSynWidget) {
                L3((InviteType3ContactSynWidget) contactSynWidget, contactSyncReferralData.getCampaignId());
            } else if (contactSynWidget instanceof FaqContactSynWidget) {
                N3((FaqContactSynWidget) contactSynWidget);
            } else if (contactSynWidget instanceof ErrorContactSyncWidget) {
                M3((ErrorContactSyncWidget) contactSynWidget);
            }
        }
        this.o.setValue(new in.swiggy.android.composer.feature.referral.data.s(this.n, null));
    }

    public final void q4(in.swiggy.android.analytics.interfaces.a aVar) {
        aVar.getClass();
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        bVar.f39164a = aVar;
    }

    public final boolean r4() {
        return this.p;
    }

    public final boolean s4() {
        return this.q;
    }

    public final void t4(String str) {
        in.swiggy.android.analytics.gtm.c cVarF;
        in.swiggy.android.analytics.interfaces.a aVar;
        str.getClass();
        String str2 = str.equals(ContactPermissionState.GRANTED.getType()) ? "ok" : "don't_allow";
        String strT3 = T3();
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (strT3 == null) {
            strT3 = "";
        }
        String strD = in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.b("{}", "flow_type", strT3), "click_type", str2);
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarF = aVar2.f(9999, "referral-landing", "click-contact-permission-card", "", strD)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.d(cVarF);
    }

    public final void u4() {
        String str;
        in.swiggy.android.analytics.gtm.c cVarQ;
        in.swiggy.android.analytics.interfaces.a aVar;
        String strT3 = T3();
        in.swiggy.android.crosspollination.feature.productexpiryalert.analytics.b bVar = this.f62568a;
        bVar.getClass();
        if (strT3 == null) {
            strT3 = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("flow_type", strT3);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str = string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            str = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = bVar.f39164a;
        if (aVar2 == null || (cVarQ = aVar2.q("referral-landing", "impression-contact-permission-card", "-", "-", str)) == null || (aVar = bVar.f39164a) == null) {
            return;
        }
        aVar.a(cVarQ);
    }

    public final void w4() {
        ArrayList arrayList;
        o oVar = this.b;
        List listA = oVar.a();
        if (listA != null) {
            List list = listA;
            arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((in.swiggy.android.composer.feature.referral.data.b) it.next()).b);
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            D4();
        } else {
            kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(new kotlinx.coroutines.flow.n(this.f62570d.b(new in.swiggy.android.tejas.feature.referral.model.c(oVar.f62641h, arrayList)), new ReferralViewModel$makePhoneNoPostApiCall$1$1(this, null), 1), new ReferralViewModel$makePhoneNoPostApiCall$1$2(this, listA, null), 3), ViewModelKt.getViewModelScope(this));
        }
    }

    public final void x4(String str) {
        str.getClass();
        this.r = str;
    }

    public final void y4(boolean z) {
        this.p = z;
    }
}
