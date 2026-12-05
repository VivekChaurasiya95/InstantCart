package in.swiggy.android.dogallery.viewmodels.menu;

import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.feature.dineout.menu.model.MenuImages;
import in.swiggy.android.tejas.commons.feature.dineout.menu.model.MenuImagesEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.model.Media;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements in.swiggy.android.mvvm.base.a, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f47181a;
    public final ThemeType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MenuImagesEntity f47182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j f47183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d0 f47184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public k f47185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f47186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f47187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.discovery.services.d f47188i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f47189j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f47190k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f47191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f47192m;
    public final Lazy n;
    public final Lazy o;

    public e(BusinessLine businessLine, ThemeType themeType, MenuImagesEntity menuImagesEntity) {
        businessLine.getClass();
        themeType.getClass();
        menuImagesEntity.getClass();
        this.f47181a = businessLine;
        this.b = themeType;
        this.f47182c = menuImagesEntity;
        final int i2 = 1;
        this.f47189j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dogallery.viewmodels.menu.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                CtaMetaInfo meta;
                String ctaImage;
                ThemeInfo defaultMode;
                String backgroundColor;
                int i3 = i2;
                e eVar = this.b;
                switch (i3) {
                    case 0:
                        e eVar2 = this.b;
                        MenuImagesEntity menuImagesEntity2 = eVar2.f47182c;
                        List<MediaCardData> mediaCards = menuImagesEntity2.getData().getMediaCards();
                        ArrayList arrayList = new ArrayList(b0.q(mediaCards, 10));
                        for (MediaCardData mediaCardData : mediaCards) {
                            String title = mediaCardData.getTitle();
                            String countDescription = mediaCardData.getCountDescription();
                            int autoPlayDuration = mediaCardData.getAutoPlayDuration();
                            CTA cta = mediaCardData.getCta();
                            List<MediaCardData> mediaCards2 = menuImagesEntity2.getData().getMediaCards();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it = mediaCards2.iterator();
                            while (it.hasNext()) {
                                f0.u(((MediaCardData) it.next()).getMediaFiles(), arrayList2);
                            }
                            MediaCardData mediaCardData2 = new MediaCardData(title, countDescription, autoPlayDuration, cta, arrayList2, mediaCardData.getAnalyticsInfo());
                            h hVar = (h) eVar2.f47189j.getF87262a();
                            k kVar = eVar2.f47185f;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar = eVar2.f47186g;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ContainerStyleV2 menuImagesContainerStyle = menuImagesEntity2.getData().getMenuImagesContainerStyle();
                            String theme = menuImagesEntity2.getData().getTheme();
                            MenuImagesViewModel$mediaCards$2$1$1 menuImagesViewModel$mediaCards$2$1$1 = new MenuImagesViewModel$mediaCards$2$1$1(1, eVar2, e.class, "onMediaCardClick", "onMediaCardClick(Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardData;)V", 0);
                            Media media = (Media) CollectionsKt.firstOrNull(mediaCardData.getMediaFiles());
                            arrayList.add(new b(mediaCardData2, hVar, kVar, cVar, menuImagesContainerStyle, theme, menuImagesViewModel$mediaCards$2$1$1, media != null ? media.getUrl() : null, eVar2.f47181a == BusinessLine.Dineout && in.swiggy.android.menu.header.s.w(eVar2.b)));
                        }
                        return arrayList;
                    case 1:
                        j jVar = eVar.f47183d;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        BusinessLine businessLine2 = eVar.f47181a;
                        BusinessLine businessLine3 = BusinessLine.Dineout;
                        boolean z2 = businessLine2 == businessLine3 && in.swiggy.android.menu.header.s.w(eVar.b);
                        j jVar2 = eVar.f47183d;
                        if (jVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        if (z2) {
                            d0 d0Var = eVar.f47184e;
                            if (d0Var == null) {
                                Intrinsics.l("themeManager");
                                throw null;
                            }
                            if (d0Var.h()) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        return j.a(jVar2, businessLine3, null, null, z2, z, 254);
                    case 3:
                        k kVar2 = eVar.f47185f;
                        if (kVar2 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ = kVar2.q();
                        String bgImage = eVar.f47182c.getData().getBgImage();
                        if (bgImage != null) {
                            return ((h) eVar.f47190k.getF87262a()).b(0, iQ, bgImage);
                        }
                        return null;
                    case 4:
                        k kVar3 = eVar.f47185f;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ2 = kVar3.q();
                        CTA searchCta = eVar.f47182c.getData().getSearchCta();
                        if (searchCta == null || (meta = searchCta.getMeta()) == null || (ctaImage = meta.getCtaImage()) == null) {
                            return null;
                        }
                        return ((h) eVar.f47190k.getF87262a()).b(0, iQ2, ctaImage);
                    default:
                        WidgetTheme widgetTheme = eVar.f47182c.getData().getWidgetTheme();
                        if (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (backgroundColor = defaultMode.getBackgroundColor()) == null) {
                            return null;
                        }
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(backgroundColor, 0));
                }
            }
        });
        final int i3 = 2;
        this.f47190k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dogallery.viewmodels.menu.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                CtaMetaInfo meta;
                String ctaImage;
                ThemeInfo defaultMode;
                String backgroundColor;
                int i4 = i3;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        e eVar2 = this.b;
                        MenuImagesEntity menuImagesEntity2 = eVar2.f47182c;
                        List<MediaCardData> mediaCards = menuImagesEntity2.getData().getMediaCards();
                        ArrayList arrayList = new ArrayList(b0.q(mediaCards, 10));
                        for (MediaCardData mediaCardData : mediaCards) {
                            String title = mediaCardData.getTitle();
                            String countDescription = mediaCardData.getCountDescription();
                            int autoPlayDuration = mediaCardData.getAutoPlayDuration();
                            CTA cta = mediaCardData.getCta();
                            List<MediaCardData> mediaCards2 = menuImagesEntity2.getData().getMediaCards();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it = mediaCards2.iterator();
                            while (it.hasNext()) {
                                f0.u(((MediaCardData) it.next()).getMediaFiles(), arrayList2);
                            }
                            MediaCardData mediaCardData2 = new MediaCardData(title, countDescription, autoPlayDuration, cta, arrayList2, mediaCardData.getAnalyticsInfo());
                            h hVar = (h) eVar2.f47189j.getF87262a();
                            k kVar = eVar2.f47185f;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar = eVar2.f47186g;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ContainerStyleV2 menuImagesContainerStyle = menuImagesEntity2.getData().getMenuImagesContainerStyle();
                            String theme = menuImagesEntity2.getData().getTheme();
                            MenuImagesViewModel$mediaCards$2$1$1 menuImagesViewModel$mediaCards$2$1$1 = new MenuImagesViewModel$mediaCards$2$1$1(1, eVar2, e.class, "onMediaCardClick", "onMediaCardClick(Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardData;)V", 0);
                            Media media = (Media) CollectionsKt.firstOrNull(mediaCardData.getMediaFiles());
                            arrayList.add(new b(mediaCardData2, hVar, kVar, cVar, menuImagesContainerStyle, theme, menuImagesViewModel$mediaCards$2$1$1, media != null ? media.getUrl() : null, eVar2.f47181a == BusinessLine.Dineout && in.swiggy.android.menu.header.s.w(eVar2.b)));
                        }
                        return arrayList;
                    case 1:
                        j jVar = eVar.f47183d;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        BusinessLine businessLine2 = eVar.f47181a;
                        BusinessLine businessLine3 = BusinessLine.Dineout;
                        boolean z2 = businessLine2 == businessLine3 && in.swiggy.android.menu.header.s.w(eVar.b);
                        j jVar2 = eVar.f47183d;
                        if (jVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        if (z2) {
                            d0 d0Var = eVar.f47184e;
                            if (d0Var == null) {
                                Intrinsics.l("themeManager");
                                throw null;
                            }
                            if (d0Var.h()) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        return j.a(jVar2, businessLine3, null, null, z2, z, 254);
                    case 3:
                        k kVar2 = eVar.f47185f;
                        if (kVar2 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ = kVar2.q();
                        String bgImage = eVar.f47182c.getData().getBgImage();
                        if (bgImage != null) {
                            return ((h) eVar.f47190k.getF87262a()).b(0, iQ, bgImage);
                        }
                        return null;
                    case 4:
                        k kVar3 = eVar.f47185f;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ2 = kVar3.q();
                        CTA searchCta = eVar.f47182c.getData().getSearchCta();
                        if (searchCta == null || (meta = searchCta.getMeta()) == null || (ctaImage = meta.getCtaImage()) == null) {
                            return null;
                        }
                        return ((h) eVar.f47190k.getF87262a()).b(0, iQ2, ctaImage);
                    default:
                        WidgetTheme widgetTheme = eVar.f47182c.getData().getWidgetTheme();
                        if (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (backgroundColor = defaultMode.getBackgroundColor()) == null) {
                            return null;
                        }
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(backgroundColor, 0));
                }
            }
        });
        final int i4 = 3;
        this.f47191l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dogallery.viewmodels.menu.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                CtaMetaInfo meta;
                String ctaImage;
                ThemeInfo defaultMode;
                String backgroundColor;
                int i5 = i4;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        e eVar2 = this.b;
                        MenuImagesEntity menuImagesEntity2 = eVar2.f47182c;
                        List<MediaCardData> mediaCards = menuImagesEntity2.getData().getMediaCards();
                        ArrayList arrayList = new ArrayList(b0.q(mediaCards, 10));
                        for (MediaCardData mediaCardData : mediaCards) {
                            String title = mediaCardData.getTitle();
                            String countDescription = mediaCardData.getCountDescription();
                            int autoPlayDuration = mediaCardData.getAutoPlayDuration();
                            CTA cta = mediaCardData.getCta();
                            List<MediaCardData> mediaCards2 = menuImagesEntity2.getData().getMediaCards();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it = mediaCards2.iterator();
                            while (it.hasNext()) {
                                f0.u(((MediaCardData) it.next()).getMediaFiles(), arrayList2);
                            }
                            MediaCardData mediaCardData2 = new MediaCardData(title, countDescription, autoPlayDuration, cta, arrayList2, mediaCardData.getAnalyticsInfo());
                            h hVar = (h) eVar2.f47189j.getF87262a();
                            k kVar = eVar2.f47185f;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar = eVar2.f47186g;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ContainerStyleV2 menuImagesContainerStyle = menuImagesEntity2.getData().getMenuImagesContainerStyle();
                            String theme = menuImagesEntity2.getData().getTheme();
                            MenuImagesViewModel$mediaCards$2$1$1 menuImagesViewModel$mediaCards$2$1$1 = new MenuImagesViewModel$mediaCards$2$1$1(1, eVar2, e.class, "onMediaCardClick", "onMediaCardClick(Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardData;)V", 0);
                            Media media = (Media) CollectionsKt.firstOrNull(mediaCardData.getMediaFiles());
                            arrayList.add(new b(mediaCardData2, hVar, kVar, cVar, menuImagesContainerStyle, theme, menuImagesViewModel$mediaCards$2$1$1, media != null ? media.getUrl() : null, eVar2.f47181a == BusinessLine.Dineout && in.swiggy.android.menu.header.s.w(eVar2.b)));
                        }
                        return arrayList;
                    case 1:
                        j jVar = eVar.f47183d;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        BusinessLine businessLine2 = eVar.f47181a;
                        BusinessLine businessLine3 = BusinessLine.Dineout;
                        boolean z2 = businessLine2 == businessLine3 && in.swiggy.android.menu.header.s.w(eVar.b);
                        j jVar2 = eVar.f47183d;
                        if (jVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        if (z2) {
                            d0 d0Var = eVar.f47184e;
                            if (d0Var == null) {
                                Intrinsics.l("themeManager");
                                throw null;
                            }
                            if (d0Var.h()) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        return j.a(jVar2, businessLine3, null, null, z2, z, 254);
                    case 3:
                        k kVar2 = eVar.f47185f;
                        if (kVar2 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ = kVar2.q();
                        String bgImage = eVar.f47182c.getData().getBgImage();
                        if (bgImage != null) {
                            return ((h) eVar.f47190k.getF87262a()).b(0, iQ, bgImage);
                        }
                        return null;
                    case 4:
                        k kVar3 = eVar.f47185f;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ2 = kVar3.q();
                        CTA searchCta = eVar.f47182c.getData().getSearchCta();
                        if (searchCta == null || (meta = searchCta.getMeta()) == null || (ctaImage = meta.getCtaImage()) == null) {
                            return null;
                        }
                        return ((h) eVar.f47190k.getF87262a()).b(0, iQ2, ctaImage);
                    default:
                        WidgetTheme widgetTheme = eVar.f47182c.getData().getWidgetTheme();
                        if (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (backgroundColor = defaultMode.getBackgroundColor()) == null) {
                            return null;
                        }
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(backgroundColor, 0));
                }
            }
        });
        final int i5 = 4;
        this.f47192m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dogallery.viewmodels.menu.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                CtaMetaInfo meta;
                String ctaImage;
                ThemeInfo defaultMode;
                String backgroundColor;
                int i6 = i5;
                e eVar = this.b;
                switch (i6) {
                    case 0:
                        e eVar2 = this.b;
                        MenuImagesEntity menuImagesEntity2 = eVar2.f47182c;
                        List<MediaCardData> mediaCards = menuImagesEntity2.getData().getMediaCards();
                        ArrayList arrayList = new ArrayList(b0.q(mediaCards, 10));
                        for (MediaCardData mediaCardData : mediaCards) {
                            String title = mediaCardData.getTitle();
                            String countDescription = mediaCardData.getCountDescription();
                            int autoPlayDuration = mediaCardData.getAutoPlayDuration();
                            CTA cta = mediaCardData.getCta();
                            List<MediaCardData> mediaCards2 = menuImagesEntity2.getData().getMediaCards();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it = mediaCards2.iterator();
                            while (it.hasNext()) {
                                f0.u(((MediaCardData) it.next()).getMediaFiles(), arrayList2);
                            }
                            MediaCardData mediaCardData2 = new MediaCardData(title, countDescription, autoPlayDuration, cta, arrayList2, mediaCardData.getAnalyticsInfo());
                            h hVar = (h) eVar2.f47189j.getF87262a();
                            k kVar = eVar2.f47185f;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar = eVar2.f47186g;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ContainerStyleV2 menuImagesContainerStyle = menuImagesEntity2.getData().getMenuImagesContainerStyle();
                            String theme = menuImagesEntity2.getData().getTheme();
                            MenuImagesViewModel$mediaCards$2$1$1 menuImagesViewModel$mediaCards$2$1$1 = new MenuImagesViewModel$mediaCards$2$1$1(1, eVar2, e.class, "onMediaCardClick", "onMediaCardClick(Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardData;)V", 0);
                            Media media = (Media) CollectionsKt.firstOrNull(mediaCardData.getMediaFiles());
                            arrayList.add(new b(mediaCardData2, hVar, kVar, cVar, menuImagesContainerStyle, theme, menuImagesViewModel$mediaCards$2$1$1, media != null ? media.getUrl() : null, eVar2.f47181a == BusinessLine.Dineout && in.swiggy.android.menu.header.s.w(eVar2.b)));
                        }
                        return arrayList;
                    case 1:
                        j jVar = eVar.f47183d;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        BusinessLine businessLine2 = eVar.f47181a;
                        BusinessLine businessLine3 = BusinessLine.Dineout;
                        boolean z2 = businessLine2 == businessLine3 && in.swiggy.android.menu.header.s.w(eVar.b);
                        j jVar2 = eVar.f47183d;
                        if (jVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        if (z2) {
                            d0 d0Var = eVar.f47184e;
                            if (d0Var == null) {
                                Intrinsics.l("themeManager");
                                throw null;
                            }
                            if (d0Var.h()) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        return j.a(jVar2, businessLine3, null, null, z2, z, 254);
                    case 3:
                        k kVar2 = eVar.f47185f;
                        if (kVar2 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ = kVar2.q();
                        String bgImage = eVar.f47182c.getData().getBgImage();
                        if (bgImage != null) {
                            return ((h) eVar.f47190k.getF87262a()).b(0, iQ, bgImage);
                        }
                        return null;
                    case 4:
                        k kVar3 = eVar.f47185f;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ2 = kVar3.q();
                        CTA searchCta = eVar.f47182c.getData().getSearchCta();
                        if (searchCta == null || (meta = searchCta.getMeta()) == null || (ctaImage = meta.getCtaImage()) == null) {
                            return null;
                        }
                        return ((h) eVar.f47190k.getF87262a()).b(0, iQ2, ctaImage);
                    default:
                        WidgetTheme widgetTheme = eVar.f47182c.getData().getWidgetTheme();
                        if (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (backgroundColor = defaultMode.getBackgroundColor()) == null) {
                            return null;
                        }
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(backgroundColor, 0));
                }
            }
        });
        final int i6 = 5;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dogallery.viewmodels.menu.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                CtaMetaInfo meta;
                String ctaImage;
                ThemeInfo defaultMode;
                String backgroundColor;
                int i7 = i6;
                e eVar = this.b;
                switch (i7) {
                    case 0:
                        e eVar2 = this.b;
                        MenuImagesEntity menuImagesEntity2 = eVar2.f47182c;
                        List<MediaCardData> mediaCards = menuImagesEntity2.getData().getMediaCards();
                        ArrayList arrayList = new ArrayList(b0.q(mediaCards, 10));
                        for (MediaCardData mediaCardData : mediaCards) {
                            String title = mediaCardData.getTitle();
                            String countDescription = mediaCardData.getCountDescription();
                            int autoPlayDuration = mediaCardData.getAutoPlayDuration();
                            CTA cta = mediaCardData.getCta();
                            List<MediaCardData> mediaCards2 = menuImagesEntity2.getData().getMediaCards();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it = mediaCards2.iterator();
                            while (it.hasNext()) {
                                f0.u(((MediaCardData) it.next()).getMediaFiles(), arrayList2);
                            }
                            MediaCardData mediaCardData2 = new MediaCardData(title, countDescription, autoPlayDuration, cta, arrayList2, mediaCardData.getAnalyticsInfo());
                            h hVar = (h) eVar2.f47189j.getF87262a();
                            k kVar = eVar2.f47185f;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar = eVar2.f47186g;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ContainerStyleV2 menuImagesContainerStyle = menuImagesEntity2.getData().getMenuImagesContainerStyle();
                            String theme = menuImagesEntity2.getData().getTheme();
                            MenuImagesViewModel$mediaCards$2$1$1 menuImagesViewModel$mediaCards$2$1$1 = new MenuImagesViewModel$mediaCards$2$1$1(1, eVar2, e.class, "onMediaCardClick", "onMediaCardClick(Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardData;)V", 0);
                            Media media = (Media) CollectionsKt.firstOrNull(mediaCardData.getMediaFiles());
                            arrayList.add(new b(mediaCardData2, hVar, kVar, cVar, menuImagesContainerStyle, theme, menuImagesViewModel$mediaCards$2$1$1, media != null ? media.getUrl() : null, eVar2.f47181a == BusinessLine.Dineout && in.swiggy.android.menu.header.s.w(eVar2.b)));
                        }
                        return arrayList;
                    case 1:
                        j jVar = eVar.f47183d;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        BusinessLine businessLine2 = eVar.f47181a;
                        BusinessLine businessLine3 = BusinessLine.Dineout;
                        boolean z2 = businessLine2 == businessLine3 && in.swiggy.android.menu.header.s.w(eVar.b);
                        j jVar2 = eVar.f47183d;
                        if (jVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        if (z2) {
                            d0 d0Var = eVar.f47184e;
                            if (d0Var == null) {
                                Intrinsics.l("themeManager");
                                throw null;
                            }
                            if (d0Var.h()) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        return j.a(jVar2, businessLine3, null, null, z2, z, 254);
                    case 3:
                        k kVar2 = eVar.f47185f;
                        if (kVar2 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ = kVar2.q();
                        String bgImage = eVar.f47182c.getData().getBgImage();
                        if (bgImage != null) {
                            return ((h) eVar.f47190k.getF87262a()).b(0, iQ, bgImage);
                        }
                        return null;
                    case 4:
                        k kVar3 = eVar.f47185f;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ2 = kVar3.q();
                        CTA searchCta = eVar.f47182c.getData().getSearchCta();
                        if (searchCta == null || (meta = searchCta.getMeta()) == null || (ctaImage = meta.getCtaImage()) == null) {
                            return null;
                        }
                        return ((h) eVar.f47190k.getF87262a()).b(0, iQ2, ctaImage);
                    default:
                        WidgetTheme widgetTheme = eVar.f47182c.getData().getWidgetTheme();
                        if (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (backgroundColor = defaultMode.getBackgroundColor()) == null) {
                            return null;
                        }
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(backgroundColor, 0));
                }
            }
        });
        final int i7 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dogallery.viewmodels.menu.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:48:0x00b0  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean z;
                CtaMetaInfo meta;
                String ctaImage;
                ThemeInfo defaultMode;
                String backgroundColor;
                int i8 = i7;
                e eVar = this.b;
                switch (i8) {
                    case 0:
                        e eVar2 = this.b;
                        MenuImagesEntity menuImagesEntity2 = eVar2.f47182c;
                        List<MediaCardData> mediaCards = menuImagesEntity2.getData().getMediaCards();
                        ArrayList arrayList = new ArrayList(b0.q(mediaCards, 10));
                        for (MediaCardData mediaCardData : mediaCards) {
                            String title = mediaCardData.getTitle();
                            String countDescription = mediaCardData.getCountDescription();
                            int autoPlayDuration = mediaCardData.getAutoPlayDuration();
                            CTA cta = mediaCardData.getCta();
                            List<MediaCardData> mediaCards2 = menuImagesEntity2.getData().getMediaCards();
                            ArrayList arrayList2 = new ArrayList();
                            Iterator<T> it = mediaCards2.iterator();
                            while (it.hasNext()) {
                                f0.u(((MediaCardData) it.next()).getMediaFiles(), arrayList2);
                            }
                            MediaCardData mediaCardData2 = new MediaCardData(title, countDescription, autoPlayDuration, cta, arrayList2, mediaCardData.getAnalyticsInfo());
                            h hVar = (h) eVar2.f47189j.getF87262a();
                            k kVar = eVar2.f47185f;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            in.swiggy.android.commons.utils.contextservice.c cVar = eVar2.f47186g;
                            if (cVar == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            ContainerStyleV2 menuImagesContainerStyle = menuImagesEntity2.getData().getMenuImagesContainerStyle();
                            String theme = menuImagesEntity2.getData().getTheme();
                            MenuImagesViewModel$mediaCards$2$1$1 menuImagesViewModel$mediaCards$2$1$1 = new MenuImagesViewModel$mediaCards$2$1$1(1, eVar2, e.class, "onMediaCardClick", "onMediaCardClick(Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardData;)V", 0);
                            Media media = (Media) CollectionsKt.firstOrNull(mediaCardData.getMediaFiles());
                            arrayList.add(new b(mediaCardData2, hVar, kVar, cVar, menuImagesContainerStyle, theme, menuImagesViewModel$mediaCards$2$1$1, media != null ? media.getUrl() : null, eVar2.f47181a == BusinessLine.Dineout && in.swiggy.android.menu.header.s.w(eVar2.b)));
                        }
                        return arrayList;
                    case 1:
                        j jVar = eVar.f47183d;
                        if (jVar != null) {
                            return j.a(jVar, BusinessLine.Dineout, null, null, false, false, 1022);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    case 2:
                        BusinessLine businessLine2 = eVar.f47181a;
                        BusinessLine businessLine3 = BusinessLine.Dineout;
                        boolean z2 = businessLine2 == businessLine3 && in.swiggy.android.menu.header.s.w(eVar.b);
                        j jVar2 = eVar.f47183d;
                        if (jVar2 == null) {
                            Intrinsics.l("dlsImageUrlBuilder");
                            throw null;
                        }
                        if (z2) {
                            d0 d0Var = eVar.f47184e;
                            if (d0Var == null) {
                                Intrinsics.l("themeManager");
                                throw null;
                            }
                            if (d0Var.h()) {
                                z = true;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        return j.a(jVar2, businessLine3, null, null, z2, z, 254);
                    case 3:
                        k kVar2 = eVar.f47185f;
                        if (kVar2 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ = kVar2.q();
                        String bgImage = eVar.f47182c.getData().getBgImage();
                        if (bgImage != null) {
                            return ((h) eVar.f47190k.getF87262a()).b(0, iQ, bgImage);
                        }
                        return null;
                    case 4:
                        k kVar3 = eVar.f47185f;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        int iQ2 = kVar3.q();
                        CTA searchCta = eVar.f47182c.getData().getSearchCta();
                        if (searchCta == null || (meta = searchCta.getMeta()) == null || (ctaImage = meta.getCtaImage()) == null) {
                            return null;
                        }
                        return ((h) eVar.f47190k.getF87262a()).b(0, iQ2, ctaImage);
                    default:
                        WidgetTheme widgetTheme = eVar.f47182c.getData().getWidgetTheme();
                        if (widgetTheme == null || (defaultMode = widgetTheme.getDefaultMode()) == null || (backgroundColor = defaultMode.getBackgroundColor()) == null) {
                            return null;
                        }
                        return Integer.valueOf(com.facebook.appevents.internal.e.Q(backgroundColor, 0));
                }
            }
        });
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        in.swiggy.android.analytics.gtm.c cVarB;
        c cVar = this.f47187h;
        if (cVar == null) {
            Intrinsics.l("analyticsHandler");
            throw null;
        }
        MenuImages data = this.f47182c.getData();
        data.getClass();
        AnalyticsData analyticsInfo = data.getAnalyticsInfo();
        if (analyticsInfo == null || (cVarB = cVar.b.b(analyticsInfo)) == null) {
            return;
        }
        cVar.f47179a.a(cVarB);
    }
}
