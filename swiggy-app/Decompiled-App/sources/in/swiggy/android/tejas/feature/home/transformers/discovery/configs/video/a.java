package in.swiggy.android.tejas.feature.home.transformers.discovery.configs.video;

import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.BottomStickyWidget;
import com.swiggy.gandalf.widgets.v2.CPPopupWidget;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.DiscoveryWidget;
import com.swiggy.gandalf.widgets.v2.EventTriggerCtaConfig;
import com.swiggy.gandalf.widgets.v2.FloatyWidget;
import com.swiggy.gandalf.widgets.v2.FollowupNudges;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import com.swiggy.gandalf.widgets.v2.IplMenuFloatyWidget;
import com.swiggy.gandalf.widgets.v2.MultiCTAPopUp;
import com.swiggy.gandalf.widgets.v2.PopUpWidget;
import com.swiggy.gandalf.widgets.v2.PostOrderReminderWidget;
import com.swiggy.gandalf.widgets.v2.TrackPageHalfCardInfo;
import com.swiggy.gandalf.widgets.v2.VideoPopup;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.utils.HomeConfigData;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.bot.e;
import in.swiggy.android.tejas.feature.home.model.pageconfig.f;
import in.swiggy.android.tejas.feature.home.transformers.config.dynamicpopup.h;
import in.swiggy.android.tejas.feature.home.transformers.pageconfig.dbbpopup.d;
import in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    @NotNull
    private final d bottomBarPopupTransformer;

    @NotNull
    private final c bottomMediaSheetTransformer;

    @NotNull
    private final c bottomStickyWidgetTransformer;

    @NotNull
    private final c eventTriggerCtaConfigTransformer;

    @NotNull
    private final c floatyWidgetTransformer;

    @NotNull
    private final c followUpNudgeEntityTransformerV2;

    @NotNull
    private final c halfCardInfoTransformer;

    @NotNull
    private final c iplFloatyWidgetTransformer;

    @NotNull
    private final c iplMenuFloatyWidgetTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.config.multictapopup.a multiCTAPopUpTransformer;

    @NotNull
    private final h popUpWidgetTransformer;

    @NotNull
    private final c productExpiryAlertTransformerV2;

    @NotNull
    private final c videoTransformer;

    public a(in.swiggy.android.tejas.feature.home.transformers.config.video.c cVar, h hVar, d dVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottommediasheet.a aVar, in.swiggy.android.tejas.transformer.c cVar2, c cVar3, in.swiggy.android.tejas.feature.tracking.remindNudge.transformers.a aVar2, b bVar, in.swiggy.android.tejas.feature.home.transformers.pageconfig.floatywidget.c cVar4, in.swiggy.android.tejas.feature.home.transformers.config.multictapopup.a aVar3, in.swiggy.android.tejas.feature.bot.transformers.c cVar5, in.swiggy.android.tejas.feature.home.transformers.pageconfig.eventtriggercta.b bVar2, in.swiggy.android.tejas.feature.home.transformers.pageconfig.bottomstickywidget.a aVar4) {
        cVar3.getClass();
        this.videoTransformer = cVar;
        this.popUpWidgetTransformer = hVar;
        this.bottomBarPopupTransformer = dVar;
        this.bottomMediaSheetTransformer = aVar;
        this.productExpiryAlertTransformerV2 = cVar2;
        this.floatyWidgetTransformer = cVar3;
        this.halfCardInfoTransformer = aVar2;
        this.iplFloatyWidgetTransformer = bVar;
        this.iplMenuFloatyWidgetTransformer = cVar4;
        this.multiCTAPopUpTransformer = aVar3;
        this.followUpNudgeEntityTransformerV2 = cVar5;
        this.eventTriggerCtaConfigTransformer = bVar2;
        this.bottomStickyWidgetTransformer = aVar4;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        BottomStickyWidget bottomStickyWidget;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottomstickywidget.a aVar;
        EventTriggerCtaConfig eventTriggerCtaConfig;
        in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b bVar;
        FollowupNudges followupNudges;
        e eVar;
        IplMenuFloatyWidget iplMenuFloatyWidget;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c cVar;
        IplFloatyWidget iplFloatyWidget;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a aVar2;
        FloatyWidget floatyWidget;
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar2;
        TrackPageHalfCardInfo trackPageHalfCardInfo;
        in.swiggy.android.tejas.feature.tracking.remindNudge.model.b bVar3;
        PostOrderReminderWidget postOrderReminderWidget;
        in.swiggy.android.tejas.oldapi.models.track.pageconfig.e eVar2;
        DiscoveryWidget discoveryWidget;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar3;
        MultiCTAPopUp multiCTAPopUp;
        CPPopupWidget cPPopupWidget;
        PopUpWidget popUpWidget;
        VideoPopup videoPopup;
        in.swiggy.android.tejas.feature.home.model.pageconfig.h hVar;
        HomeConfigData homeConfigData = (HomeConfigData) obj;
        homeConfigData.getClass();
        List<Card> config_info = homeConfigData.getPageConfig().getConfig_info();
        ArrayList arrayList = new ArrayList();
        for (Card card : config_info) {
            AnyMessage card2 = card.getCard();
            if (card2 != null && (videoPopup = (VideoPopup) card2.unpackOrNull(VideoPopup.ADAPTER)) != null && (hVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.h) this.videoTransformer.transform(videoPopup)) != null) {
                Map<String, Object> extraData = homeConfigData.getExtraData();
                Object obj2 = extraData != null ? extraData.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (str == null) {
                    str = "null";
                }
                hVar.setRequestId(str);
                arrayList.add(hVar);
            }
            AnyMessage card3 = card.getCard();
            if (card3 != null && (popUpWidget = (PopUpWidget) card3.unpackOrNull(PopUpWidget.ADAPTER)) != null) {
                f fVarTransform = this.popUpWidgetTransformer.transform(popUpWidget);
                Map<String, Object> extraData2 = homeConfigData.getExtraData();
                Object obj3 = extraData2 != null ? extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
                String str2 = obj3 instanceof String ? (String) obj3 : null;
                if (str2 == null) {
                    str2 = "null";
                }
                fVarTransform.setRequestId(str2);
                arrayList.add(fVarTransform);
            }
            AnyMessage card4 = card.getCard();
            if (card4 != null && (cPPopupWidget = (CPPopupWidget) card4.unpackOrNull(CPPopupWidget.ADAPTER)) != null) {
                in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVarTransform = this.bottomBarPopupTransformer.transform(cPPopupWidget);
                Map<String, Object> extraData3 = homeConfigData.getExtraData();
                Object obj4 = extraData3 != null ? extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
                String str3 = obj4 instanceof String ? (String) obj4 : null;
                if (str3 == null) {
                    str3 = "null";
                }
                aVarTransform.setRequestId(str3);
                arrayList.add(aVarTransform);
            }
            AnyMessage card5 = card.getCard();
            if (card5 != null && (multiCTAPopUp = (MultiCTAPopUp) card5.unpackOrNull(MultiCTAPopUp.ADAPTER)) != null) {
                in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVarTransform2 = this.multiCTAPopUpTransformer.transform(multiCTAPopUp);
                Map<String, Object> extraData4 = homeConfigData.getExtraData();
                Object obj5 = extraData4 != null ? extraData4.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID) : null;
                String str4 = obj5 instanceof String ? (String) obj5 : null;
                aVarTransform2.setRequestId(str4 != null ? str4 : "null");
                arrayList.add(aVarTransform2);
            }
            AnyMessage card6 = card.getCard();
            if (card6 != null && (discoveryWidget = (DiscoveryWidget) card6.unpackOrNull(DiscoveryWidget.ADAPTER)) != null && (aVar3 = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) this.bottomMediaSheetTransformer.transform(discoveryWidget)) != null) {
                arrayList.add(aVar3);
            }
            AnyMessage card7 = card.getCard();
            if (card7 != null && (postOrderReminderWidget = (PostOrderReminderWidget) card7.unpackOrNull(PostOrderReminderWidget.ADAPTER)) != null && (eVar2 = (in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) this.productExpiryAlertTransformerV2.transform(postOrderReminderWidget)) != null) {
                arrayList.add(eVar2);
            }
            AnyMessage card8 = card.getCard();
            if (card8 != null && (trackPageHalfCardInfo = (TrackPageHalfCardInfo) card8.unpackOrNull(TrackPageHalfCardInfo.ADAPTER)) != null && (bVar3 = (in.swiggy.android.tejas.feature.tracking.remindNudge.model.b) this.halfCardInfoTransformer.transform(trackPageHalfCardInfo)) != null) {
                arrayList.add(bVar3);
            }
            AnyMessage card9 = card.getCard();
            if (card9 != null && (floatyWidget = (FloatyWidget) card9.unpackOrNull(FloatyWidget.ADAPTER)) != null && (bVar2 = (in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b) this.floatyWidgetTransformer.transform(floatyWidget)) != null) {
                arrayList.add(bVar2);
            }
            AnyMessage card10 = card.getCard();
            if (card10 != null && (iplFloatyWidget = (IplFloatyWidget) card10.unpackOrNull(IplFloatyWidget.ADAPTER)) != null && (aVar2 = (in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a) this.iplFloatyWidgetTransformer.transform(iplFloatyWidget)) != null) {
                arrayList.add(aVar2);
            }
            AnyMessage card11 = card.getCard();
            if (card11 != null && (iplMenuFloatyWidget = (IplMenuFloatyWidget) card11.unpackOrNull(IplMenuFloatyWidget.ADAPTER)) != null && (cVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c) this.iplMenuFloatyWidgetTransformer.transform(iplMenuFloatyWidget)) != null) {
                arrayList.add(cVar);
            }
            AnyMessage card12 = card.getCard();
            if (card12 != null && (followupNudges = (FollowupNudges) card12.unpackOrNull(FollowupNudges.ADAPTER)) != null && (eVar = (e) this.followUpNudgeEntityTransformerV2.transform(followupNudges)) != null) {
                arrayList.add(eVar);
            }
            AnyMessage card13 = card.getCard();
            if (card13 != null && (eventTriggerCtaConfig = (EventTriggerCtaConfig) card13.unpackOrNull(EventTriggerCtaConfig.ADAPTER)) != null && (bVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.eventtriggercta.b) this.eventTriggerCtaConfigTransformer.transform(eventTriggerCtaConfig)) != null) {
                arrayList.add(bVar);
            }
            AnyMessage card14 = card.getCard();
            if (card14 != null && (bottomStickyWidget = (BottomStickyWidget) card14.unpackOrNull(BottomStickyWidget.ADAPTER)) != null && (aVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottomstickywidget.a) this.bottomStickyWidgetTransformer.transform(bottomStickyWidget)) != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }
}
