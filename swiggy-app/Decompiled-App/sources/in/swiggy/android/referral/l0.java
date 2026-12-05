package in.swiggy.android.referral;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Build;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.composer.feature.referral.data.ReferralState;
import in.swiggy.android.composer.feature.referral.data.a1;
import in.swiggy.android.composer.feature.referral.data.c1;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.composer.feature.referral.data.g1;
import in.swiggy.android.composer.feature.referral.data.n0;
import in.swiggy.android.composer.feature.referral.data.t0;
import in.swiggy.android.composer.feature.referral.data.u0;
import in.swiggy.android.composer.feature.referral.data.v0;
import in.swiggy.android.composer.feature.referral.data.w0;
import in.swiggy.android.composer.feature.referral.data.x0;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.referral.faq.FaqModel;
import in.swiggy.android.referral.faq.ReferralFaqModel;
import in.swiggy.android.tejas.commons.feature.referral.model.Banner;
import in.swiggy.android.tejas.commons.feature.referral.model.CompactTrackerItems;
import in.swiggy.android.tejas.commons.feature.referral.model.ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.ContactSyncReferralData;
import in.swiggy.android.tejas.commons.feature.referral.model.ContactSyncReferralDataKt;
import in.swiggy.android.tejas.commons.feature.referral.model.Cta;
import in.swiggy.android.tejas.commons.feature.referral.model.ErrorContactSyncWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.FaqContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.HighlightedDescription;
import in.swiggy.android.tejas.commons.feature.referral.model.InviteType1ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.InviteType2ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.InviteType3ContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.Items;
import in.swiggy.android.tejas.commons.feature.referral.model.MastheadContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralCompactTracker;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralInfoText;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralListModel;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralPageConfigs;
import in.swiggy.android.tejas.commons.feature.referral.model.Referrals;
import in.swiggy.android.tejas.commons.feature.referral.model.Search;
import in.swiggy.android.tejas.commons.feature.referral.model.SecondaryCta;
import in.swiggy.android.tejas.commons.feature.referral.model.SwiggyMoneyContactSynWidget;
import in.swiggy.android.tejas.commons.feature.referral.model.Tab;
import in.swiggy.android.tejas.commons.feature.referral.model.TrackerContactSynWidget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 extends a0 {
    public n0 A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final dagger.a x;
    public final in.swiggy.android.analytics.newrelic.b y;
    public u1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(in.swiggy.android.tejas.feature.referral.repository.b bVar, in.swiggy.android.tejas.feature.referral.repository.a aVar, in.swiggy.android.tejas.feature.referral.b bVar2, in.swiggy.android.mvvm.services.f fVar, dagger.a aVar2, in.swiggy.android.analytics.newrelic.b bVar3, in.swiggy.android.commoninterfaces.d dVar) {
        super(bVar, aVar, bVar2, fVar, dVar);
        aVar2.getClass();
        bVar3.getClass();
        dVar.getClass();
        this.x = aVar2;
        this.y = bVar3;
        this.B = LazyKt.lazy(new h0(this, 1));
        this.C = LazyKt.lazy(new h0(this, 2));
        this.D = LazyKt.lazy(new h0(this, 3));
        this.E = LazyKt.lazy(new h0(this, 4));
    }

    @Override // in.swiggy.android.referral.a0
    public final e1 C4(Tab tab) {
        in.swiggy.android.composer.feature.referral.data.a aVar;
        Banner banner;
        List<ReferralListModel> referralList;
        Integer pageSize;
        Search search;
        Search search2;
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
        List listA4 = (tab == null || (referralList = tab.getReferralList()) == null) ? null : A4(referralList);
        if (tab == null || (banner = tab.getBanner()) == null) {
            aVar = null;
        } else {
            String title2 = banner.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            String subtitle2 = banner.getSubtitle();
            if (subtitle2 == null) {
                subtitle2 = "";
            }
            String imageId = banner.getImageId();
            String str = imageId != null ? imageId : "";
            SecondaryCta cta2 = banner.getCta();
            aVar = new in.swiggy.android.composer.feature.referral.data.a(title2, subtitle2, str, new a1(a0.z4(cta2.getTitle()), null, null, new h0(this, 22), new h0(this, 23), null, null, cta2.getType(), cta2.getLink(), 102));
        }
        return new e1(type, title, x0Var, cta, clickedCta, link, expandData, iIntValue, subtitle, aVar, this.f62573g, arrayList, listA4, new j0(this, 1), new j0(this, 2), new j0(this, 3), new j0(this, 4), new z(this, 1), new h0(this, 24));
    }

    @Override // in.swiggy.android.referral.a0
    public final void E4(List list) {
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
                boolean zContains = set.contains(bVar.b);
                bVar.f38147d = zContains ? str2 : str;
                bVar.f38148e = !zContains;
                bVar.f38149f = str2;
                arrayList3.add(Unit.f87273a);
            }
        }
    }

    @Override // in.swiggy.android.referral.a0
    public final void J3(InviteType1ContactSynWidget inviteType1ContactSynWidget) {
        in.swiggy.android.composer.feature.referral.data.p pVar;
        a1 a1Var;
        in.swiggy.android.composer.feature.referral.data.a aVar;
        ArrayList arrayList = this.n;
        ArrayList arrayListZ4 = a0.z4(inviteType1ContactSynWidget.getTitle());
        in.swiggy.android.commons.utils.contextservice.c cVarQ3 = Q3();
        String strA = ((in.swiggy.android.commons.utils.contextservice.b) cVarQ3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarQ3).r(), inviteType1ContactSynWidget.getImageId());
        Cta cta = inviteType1ContactSynWidget.getCta();
        if (cta != null) {
            pVar = new in.swiggy.android.composer.feature.referral.data.p(cta.getTitle(), new h0(this, 13), new h0(this, 14), new h0(this, 15), cta.getType(), cta.getLink());
        } else {
            pVar = null;
        }
        SecondaryCta secondaryCta = inviteType1ContactSynWidget.getSecondaryCta();
        if (secondaryCta != null) {
            a1Var = new a1(a0.z4(secondaryCta.getTitle()), null, null, new h0(this, 16), new h0(this, 17), new h0(this, 18), new h0(this, 19), secondaryCta.getType(), secondaryCta.getLink(), 6);
        } else {
            a1Var = null;
        }
        List<Tab> tabs = inviteType1ContactSynWidget.getTabs();
        e1 e1VarC4 = C4(tabs != null ? (Tab) CollectionsKt.W(0, tabs) : null);
        Referrals remind = inviteType1ContactSynWidget.getRemind();
        w0 w0VarB4 = remind != null ? B4(remind) : null;
        Banner banner = inviteType1ContactSynWidget.getBanner();
        if (banner != null) {
            String title = banner.getTitle();
            if (title == null) {
                title = "";
            }
            String subtitle = banner.getSubtitle();
            if (subtitle == null) {
                subtitle = "";
            }
            String imageId = banner.getImageId();
            String str = imageId != null ? imageId : "";
            SecondaryCta cta2 = banner.getCta();
            aVar = new in.swiggy.android.composer.feature.referral.data.a(title, subtitle, str, new a1(a0.z4(cta2.getTitle()), new h0(this, 20), new h0(this, 21), null, null, null, null, cta2.getType(), cta2.getLink(), 120));
        } else {
            aVar = null;
        }
        arrayList.add(new in.swiggy.android.composer.feature.referral.data.b0(arrayListZ4, strA, pVar, a1Var, w0VarB4, aVar, e1VarC4));
    }

    @Override // in.swiggy.android.referral.a0
    public final void K3(InviteType2ContactSynWidget inviteType2ContactSynWidget, String str) {
        e1 e1VarC4;
        in.swiggy.android.composer.feature.referral.data.a aVar;
        Object next;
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
        ArrayList arrayListZ4 = a0.z4(inviteType2ContactSynWidget.getTitle());
        in.swiggy.android.commons.utils.contextservice.c cVarQ3 = Q3();
        String strA = ((in.swiggy.android.commons.utils.contextservice.b) cVarQ3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarQ3).r(), inviteType2ContactSynWidget.getImageId());
        SecondaryCta secondaryCta = inviteType2ContactSynWidget.getSecondaryCta();
        a1 a1Var = secondaryCta != null ? new a1(a0.z4(secondaryCta.getTitle()), new h0(this, 5), new h0(this, 6), null, null, null, null, secondaryCta.getType(), secondaryCta.getLink(), 120) : null;
        List<Tab> tabs2 = inviteType2ContactSynWidget.getTabs();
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
        h0 h0Var = new h0(this, 7);
        h0 h0Var2 = new h0(this, 8);
        Banner banner = inviteType2ContactSynWidget.getBanner();
        if (banner != null) {
            String title = banner.getTitle();
            if (title == null) {
                title = "";
            }
            String subtitle = banner.getSubtitle();
            if (subtitle == null) {
                subtitle = "";
            }
            String imageId = banner.getImageId();
            String str2 = imageId != null ? imageId : "";
            SecondaryCta cta = banner.getCta();
            List<HighlightedDescription> title2 = cta.getTitle();
            if (title2 == null) {
                title2 = EmptyList.f87280a;
            }
            aVar = new in.swiggy.android.composer.feature.referral.data.a(title, subtitle, str2, new a1(a0.z4(title2), new h0(this, 10), new h0(this, 11), null, null, null, null, cta.getType(), cta.getLink(), 120));
        } else {
            aVar = null;
        }
        arrayList.add(new in.swiggy.android.composer.feature.referral.data.c0(arrayListZ4, strA, a1Var, e1VarC4, h0Var, h0Var2, aVar, 36));
    }

    @Override // in.swiggy.android.referral.a0
    public final void N3(FaqContactSynWidget faqContactSynWidget) {
        ArrayList<in.swiggy.android.composer.feature.referral.data.m> arrayList = new ArrayList();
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
                arrayList.add(new in.swiggy.android.composer.feature.referral.data.m(title, description, new k(4, this, items)));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String heading = faqContactSynWidget.getHeading();
        if (heading == null) {
            heading = "";
        }
        this.n.add(new in.swiggy.android.composer.feature.referral.data.w(heading, arrayList, new h0(this, 12)));
        String strT3 = T3();
        String str = strT3 != null ? strT3 : "";
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        for (in.swiggy.android.composer.feature.referral.data.m mVar : arrayList) {
            arrayList2.add(new FaqModel(mVar.f38251a, mVar.b));
        }
        this.w = new ReferralFaqModel(heading, str, arrayList2);
    }

    @Override // in.swiggy.android.referral.a0
    public final void O3(MastheadContactSynWidget mastheadContactSynWidget) {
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
        arrayList.add(0, new c1(referralState, mastheadContactSynWidget.getExpandedImageId(), mastheadContactSynWidget.getCollapsedImageId(), mastheadContactSynWidget.isExpandable(), mastheadContactSynWidget.getState(), mastheadContactSynWidget.getCollapsedAspectRatio(), mastheadContactSynWidget.getExpandedAspectRatio(), mastheadContactSynWidget.getShowFaqIcon(), new j0(this, 0), new j0(this, 5)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.concurrent.CancellationException, kotlin.coroutines.d] */
    /* JADX WARN: Type inference failed for: r2v8 */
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
    @Override // in.swiggy.android.referral.a0
    public final void p4(in.swiggy.android.tejas.h hVar) {
        boolean z;
        hVar.getClass();
        this.n = new ArrayList();
        ContactSyncReferralData contactSyncReferralData = (ContactSyncReferralData) ((in.swiggy.android.tejas.commons.api.models.a) hVar.c()).getData();
        ?? r2 = 0;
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
            } else {
                int i2 = 9;
                int i3 = 0;
                if (contactSynWidget instanceof TrackerContactSynWidget) {
                    TrackerContactSynWidget trackerContactSynWidget = (TrackerContactSynWidget) contactSynWidget;
                    this.n.add(new v0(trackerContactSynWidget.getType(), trackerContactSynWidget.getClaimedRewards(), trackerContactSynWidget.getClaimedRewardsText(), trackerContactSynWidget.getActiveOffers(), trackerContactSynWidget.getActiveOffersText(), trackerContactSynWidget.getTotalReferrals(), trackerContactSynWidget.getTotalReferralsText(), trackerContactSynWidget.getSuccessfulReferrals(), trackerContactSynWidget.getSuccessfulReferralsText(), trackerContactSynWidget.getBackgroundImage(), trackerContactSynWidget.getHeaderImage(), trackerContactSynWidget.getAppLogo(), trackerContactSynWidget.getTotalRewardsBackgroundImage(), new h0(this, i3), new h0(this, i2)));
                } else if (contactSynWidget instanceof ReferralPageConfigs) {
                    ReferralPageConfigs referralPageConfigs = (ReferralPageConfigs) contactSynWidget;
                    String lowerCase = StringsKt.u0(referralPageConfigs.getTheme()).toString().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    ThemeColorMode themeColorMode = lowerCase.equals("dark") ? ThemeColorMode.Dark : ThemeColorMode.TOING;
                    String background = referralPageConfigs.getBackground();
                    this.A = new n0(referralPageConfigs.getTitle(), themeColorMode, androidx.compose.ui.graphics.i0.b(Color.parseColor(String.format("#%06X", Integer.valueOf((in.swiggy.android.dlsutils.e.h(background) ? com.facebook.appevents.internal.e.Q(background, 0) : in.swiggy.android.dlsutils.e.f(background, "button_background_primary")) & 16777215)))));
                    this.n.add(new u0(referralPageConfigs.getTitle()));
                } else if (contactSynWidget instanceof ReferralInfoText) {
                    ReferralInfoText referralInfoText = (ReferralInfoText) contactSynWidget;
                    this.n.add(new t0(referralInfoText.getHeader_image(), referralInfoText.getTitle(), referralInfoText.getSubTitle()));
                } else if (contactSynWidget instanceof ReferralCompactTracker) {
                    ReferralCompactTracker referralCompactTracker = (ReferralCompactTracker) contactSynWidget;
                    ArrayList arrayList = this.n;
                    List<CompactTrackerItems> items = referralCompactTracker.getItems();
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(items, 10));
                    for (CompactTrackerItems compactTrackerItems : items) {
                        arrayList2.add(new g1(compactTrackerItems.getTitle(), compactTrackerItems.getSubTitle()));
                    }
                    arrayList.add(new in.swiggy.android.composer.feature.referral.data.u(arrayList2, new k(5, referralCompactTracker, this)));
                } else {
                    if (contactSynWidget instanceof MediaReferralData) {
                        MediaReferralData mediaReferralData = (MediaReferralData) contactSynWidget;
                        if (Intrinsics.e(mediaReferralData.getMediaType(), ContactSyncReferralDataKt.MEDIA_TYPE_RIVE)) {
                            u1 u1Var = this.z;
                            if (u1Var != 0) {
                                u1Var.e(r2);
                            }
                            q0 q0VarA = kotlinx.coroutines.flow.i.a(in.swiggy.android.composer.feature.referral.data.y.f38315a);
                            q0 q0VarA2 = kotlinx.coroutines.flow.i.a(in.swiggy.android.composer.feature.referral.data.q0.f38277a);
                            Lazy lazy = this.B;
                            int i4 = 1;
                            boolean z2 = Build.VERSION.SDK_INT < ((g0) lazy.getF87262a()).f62606a;
                            int i5 = 6;
                            List listSplit$default = StringsKt__StringsKt.split$default(((g0) lazy.getF87262a()).b, new String[]{","}, false, 0, 6, null);
                            String str = Build.MODEL;
                            str.getClass();
                            Locale locale = Locale.ROOT;
                            String lowerCase2 = str.toLowerCase(locale);
                            lowerCase2.getClass();
                            if (listSplit$default.contains(lowerCase2)) {
                                z2 = true;
                            }
                            List listSplit$default2 = StringsKt__StringsKt.split$default(((g0) lazy.getF87262a()).f62607c, new String[]{","}, false, 0, 6, null);
                            String str2 = Build.MANUFACTURER;
                            str2.getClass();
                            String lowerCase3 = str2.toLowerCase(locale);
                            lowerCase3.getClass();
                            if (listSplit$default2.contains(lowerCase3)) {
                                z2 = true;
                            }
                            kotlinx.coroutines.flow.e0 e0VarU = kotlinx.coroutines.flow.i.u(kotlinx.coroutines.flow.m.a(q0VarA, q0VarA2, new kotlinx.coroutines.flow.j(Boolean.valueOf(z2), i4), new ToingReferralViewModel$initRiveRemoteMedia$uiStateFlow$1(4, r2)), ViewModelKt.getViewModelScope(this), kotlinx.coroutines.flow.l0.f88055a, in.swiggy.android.composer.feature.referral.data.k0.f38245a);
                            boolean zBooleanValue = ((Boolean) this.D.getF87262a()).booleanValue();
                            ArrayList arrayList3 = this.n;
                            if (zBooleanValue) {
                                arrayList3.add(new in.swiggy.android.composer.feature.referral.data.i0(e0VarU, mediaReferralData, z2, new k0(this, q0VarA, q0VarA2)));
                                z = z2;
                            } else {
                                z = z2;
                                arrayList3.add(new in.swiggy.android.composer.feature.referral.data.h0(e0VarU, mediaReferralData, new j0(this, i5), new j0(this, 7), new j0(this, 8), new j0(this, 9), z, ((Boolean) this.C.getF87262a()).booleanValue(), new i0(q0VarA, 2), new i0(q0VarA, 0), new i0(q0VarA2, 1)));
                            }
                            if (!z) {
                                this.z = kotlinx.coroutines.n.w(in.swiggy.android.commons.utils.f.a(), null, null, new ToingReferralViewModel$initRiveRemoteMedia$9(this, mediaReferralData, null, q0VarA2), 3);
                            }
                        }
                    }
                    contactSyncReferralData = contactSyncReferralData;
                    r2 = 0;
                }
            }
            contactSyncReferralData = contactSyncReferralData;
            contactSyncReferralData = contactSyncReferralData;
            r2 = 0;
        }
        this.o.setValue(new in.swiggy.android.composer.feature.referral.data.s(this.n, this.A));
    }
}
