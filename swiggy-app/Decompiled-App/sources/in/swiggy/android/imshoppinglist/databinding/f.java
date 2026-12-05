package in.swiggy.android.imshoppinglist.databinding;

import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.g0;
import in.swiggy.android.menupage.databinding.o0;
import in.swiggy.android.menupage.viewmodel.v;
import in.swiggy.android.nux.databinding.c0;
import in.swiggy.android.nux.loginsignup.e0;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.r;
import in.swiggy.dls.componentkit.combinedinventory.paymodal.ui.PayModalOfferWidget;
import in.swiggy.dls.componentkit.menuitem.RecommendedMenuItemValueOffer;
import in.swiggy.dls.componentkit.reminderWidgetV2.ui.ReminderWidgetV2Item;
import in.swiggy.dls.componentkit.textbanner.TextBanner;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferPanelV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferPanelV3;
import in.swiggy.dls.giftstore_component_kit.product_item.model.ViewTypeConfig;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements androidx.databinding.i, in.swiggy.android.menupage.view.a, in.swiggy.android.payment.utility.b, in.swiggy.android.searchcommons.g, in.swiggy.android.tejas.commons.c, in.swiggy.android.view.overscroll.recycler.a, g0, in.swiggy.android.dls.imageloading.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53048a;
    public Object b;

    public f(int i2) {
        this.f53048a = i2;
        switch (i2) {
            case 15:
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                this.b = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
                break;
            default:
                this.b = new HashMap();
                break;
        }
    }

    public static String Q(String str, int i2, int i3, BusinessLine businessLine) {
        return r.a(i2, i3, 240, businessLine, str, false, false, false, false);
    }

    public static double U(double d2) {
        return (d2 / 180.0d) * 3.141592653589793d;
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void M() {
        switch (this.f53048a) {
            case 20:
                ((in.swiggy.android.widgetitem.dishfirst.item.c) this.b).getImageBadgeView().setVisibility(8);
                break;
            case 21:
                ((PayModalOfferWidget) this.b).getTooltipBinding().y.setVisibility(8);
                break;
            case 22:
                ((RecommendedMenuItemValueOffer) this.b).f81000a.f80736m.setVisibility(8);
                break;
            case 23:
                AppCompatImageView appCompatImageView = ((ReminderWidgetV2Item) this.b).f81745a.z;
                appCompatImageView.getClass();
                androidx.work.impl.utils.a.f(appCompatImageView, false);
                break;
            case 24:
                TextBanner textBanner = (TextBanner) this.b;
                textBanner.b.f80635i.setImageDrawable(textBanner.getContext().getDrawable(in.swiggy.dls.componentkit.f.placeholder_icon));
                break;
            case 25:
                androidx.work.impl.utils.a.f((ImageView) this.b, false);
                break;
            case 26:
                ImageView imageView = ((OfferPanelV2) this.b).getTooltipBinding().y;
                imageView.getClass();
                in.swiggy.android.nux.fragments.b.P(imageView, false);
                break;
            default:
                ImageView imageView2 = ((OfferPanelV3) this.b).getTooltipBinding().y;
                imageView2.getClass();
                in.swiggy.android.nux.fragments.b.P(imageView2, false);
                break;
        }
    }

    public String R(String str, GridLayout gridLayout, ItemStyle itemStyle, BusinessLine businessLine) {
        in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, itemStyle.getWidth(), itemStyle.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
        dVar.f((in.swiggy.android.commons.utils.contextservice.c) this.b);
        return Q(str, dVar.e(), dVar.d(), businessLine);
    }

    public boolean T(in.swiggy.android.widget.compact.item.v2.compose.factory.h hVar) {
        Restaurant restaurant = hVar.f69770c;
        Double dF = restaurant.f();
        if (dF == null) {
            return false;
        }
        double dDoubleValue = dF.doubleValue();
        if (dDoubleValue <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return false;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((in.swiggy.android.web.intentChooser.b) this.b).f(restaurant).getCart();
        double dW = cart.w();
        double dI0 = cart.i0();
        String strG0 = cart.g0();
        if (restaurant.e() != MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL) {
            dW = dI0;
        }
        return dW >= dDoubleValue && Intrinsics.e(strG0, restaurant.mId);
    }

    @Override // androidx.databinding.i
    public void b() {
        ObservableField observableField;
        ObservableField observableField2;
        ObservableInt observableInt;
        ObservableField observableField3;
        ObservableField observableField4;
        switch (this.f53048a) {
            case 0:
                g gVar = (g) this.b;
                String strS = com.bumptech.glide.d.S(gVar.w);
                in.swiggy.android.imshoppinglist.shoppingListV2.popup.j jVar = gVar.C;
                if (jVar != null && (observableField = jVar.s) != null) {
                    observableField.f(strS);
                    break;
                }
                break;
            case 2:
                o0 o0Var = (o0) this.b;
                String strS2 = com.bumptech.glide.d.S(o0Var.E);
                v vVar = o0Var.J;
                if (vVar != null && (observableField2 = vVar.y) != null) {
                    observableField2.f(strS2);
                    break;
                }
                break;
            case 4:
                in.swiggy.android.mxn.databinding.a aVar = (in.swiggy.android.mxn.databinding.a) this.b;
                ViewPager2 viewPager2 = aVar.y;
                viewPager2.getClass();
                int currentItem = viewPager2.getCurrentItem();
                in.swiggy.android.mxn.feature.dineout.featureAds.viewModel.d dVar = aVar.A;
                if (dVar != null && (observableInt = dVar.Y) != null) {
                    observableInt.f(currentItem);
                    break;
                }
                break;
            case 7:
                c0 c0Var = (c0) this.b;
                String strS3 = com.bumptech.glide.d.S(c0Var.D);
                e0 e0Var = c0Var.J;
                if (e0Var != null && (observableField3 = e0Var.Z) != null) {
                    observableField3.f(strS3);
                    break;
                }
                break;
            default:
                in.swiggy.android.suggesterpage.databinding.c cVar = (in.swiggy.android.suggesterpage.databinding.c) this.b;
                String strS4 = com.bumptech.glide.d.S(cVar.w);
                in.swiggy.android.searchpagecommons.o oVar = cVar.F;
                if (oVar != null && (observableField4 = oVar.V) != null) {
                    observableField4.f(strS4);
                    break;
                }
                break;
        }
    }

    @Override // in.swiggy.android.searchcommons.g
    public void c(Function1 function1) {
        Collection collectionValues = ((HashMap) this.b).values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // in.swiggy.android.searchcommons.g
    public void clear() {
        ((HashMap) this.b).clear();
    }

    @Override // in.swiggy.android.payment.utility.b
    public void e(Map map) {
        map.getClass();
        ((in.swiggy.android.payment.utility.juspay.b) this.b).r.onNext(map);
    }

    @Override // in.swiggy.android.searchcommons.g
    public void f(String str, in.swiggy.android.searchcommons.r rVar) {
        str.getClass();
        ((HashMap) this.b).put(str, rVar);
    }

    public void g(ListingCardEntity listingCardEntity, int i2, BusinessLine businessLine, LinkedHashSet linkedHashSet) {
        if (!(listingCardEntity instanceof GridEntity)) {
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) {
                in.swiggy.android.tejas.feature.home.model.staggeredgrid.d dVar = (in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity;
                for (in.swiggy.android.tejas.feature.home.model.staggeredgrid.e eVar : dVar.a().e()) {
                    Padding containerPadding = dVar.a().f().getContainerStyle().getContainerPadding();
                    float left = (i2 - containerPadding.getLeft()) - containerPadding.getRight();
                    int iJ = (int) (eVar.j() * left);
                    if (iJ < 1) {
                        iJ = 1;
                    }
                    int iD = (int) (eVar.d() * left);
                    int i3 = iD >= 1 ? iD : 1;
                    Object objC = eVar.c();
                    if (objC instanceof GridImageItem) {
                        linkedHashSet.add(Q(((GridImageItem) objC).getImageId(), iJ, i3, businessLine));
                    } else if (objC instanceof RemoteLottieItem) {
                        String thumbnail = ((RemoteLottieItem) objC).getThumbnail();
                        if (thumbnail != null) {
                            if (StringsKt.T(thumbnail)) {
                                thumbnail = null;
                            }
                            if (thumbnail != null) {
                                linkedHashSet.add(Q(thumbnail, iJ, i3, businessLine));
                            }
                        }
                    } else if (objC instanceof VideoCard) {
                        String thumbnail2 = ((VideoCard) objC).getThumbnail();
                        if (StringsKt.T(thumbnail2)) {
                            thumbnail2 = null;
                        }
                        if (thumbnail2 != null) {
                            linkedHashSet.add(Q(thumbnail2, iJ, i3, businessLine));
                        }
                    }
                }
                return;
            }
            return;
        }
        GridEntity gridEntity = (GridEntity) listingCardEntity;
        GridWidgetItem widgetItem = gridEntity.getData().getWidgetItem();
        if (widgetItem instanceof GridImageSection) {
            GridImageSection gridImageSection = (GridImageSection) widgetItem;
            Iterator<T> it = gridImageSection.getInfo().iterator();
            while (it.hasNext()) {
                linkedHashSet.add(R(((GridImageItem) it.next()).getImageId(), gridEntity.getData().getLayout(), gridImageSection.getStyle(), businessLine));
            }
            return;
        }
        if (widgetItem instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) {
            in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar = (in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) widgetItem;
            Iterator it2 = aVar.getInfo().iterator();
            while (it2.hasNext()) {
                String thumbnail3 = ((RemoteLottieEntity) it2.next()).getData().getThumbnail();
                if (thumbnail3 != null) {
                    if (StringsKt.T(thumbnail3)) {
                        thumbnail3 = null;
                    }
                    if (thumbnail3 != null) {
                        linkedHashSet.add(R(thumbnail3, gridEntity.getData().getLayout(), aVar.getItemStyle(), businessLine));
                    }
                }
            }
            return;
        }
        if (widgetItem instanceof GridMediaSection) {
            GridMediaSection gridMediaSection = (GridMediaSection) widgetItem;
            for (Object obj : gridMediaSection.getInfo()) {
                GridLayout layout = gridEntity.getData().getLayout();
                ItemStyle style = gridMediaSection.getStyle();
                if (obj instanceof GridImageItem) {
                    linkedHashSet.add(R(((GridImageItem) obj).getImageId(), layout, style, businessLine));
                } else if (obj instanceof RemoteLottieEntity) {
                    String thumbnail4 = ((RemoteLottieEntity) obj).getData().getThumbnail();
                    if (thumbnail4 != null) {
                        if (StringsKt.T(thumbnail4)) {
                            thumbnail4 = null;
                        }
                        if (thumbnail4 != null) {
                            linkedHashSet.add(R(thumbnail4, layout, style, businessLine));
                        }
                    }
                } else if (obj instanceof VideoCard) {
                    String thumbnail5 = ((VideoCard) obj).getThumbnail();
                    if (StringsKt.T(thumbnail5)) {
                        thumbnail5 = null;
                    }
                    if (thumbnail5 != null) {
                        linkedHashSet.add(R(thumbnail5, layout, style, businessLine));
                    }
                }
            }
        }
    }

    @Override // in.swiggy.android.searchcommons.g
    public in.swiggy.android.searchcommons.r get(String str) {
        str.getClass();
        return (in.swiggy.android.searchcommons.r) ((HashMap) this.b).get(str);
    }

    @Override // in.swiggy.android.imCart.g0
    public q0 h() {
        return (q0) this.b;
    }

    @Override // in.swiggy.android.view.overscroll.recycler.a
    public boolean i() {
        return !((RecyclerView) ((com.google.net.cronet.okhttptransport.b) this.b).f23455a).canScrollHorizontally(-1);
    }

    @Override // in.swiggy.android.dls.imageloading.f
    public void j() {
        switch (this.f53048a) {
            case 20:
                ((in.swiggy.android.widgetitem.dishfirst.item.c) this.b).getImageBadgeView().setVisibility(0);
                break;
            case 21:
                ((PayModalOfferWidget) this.b).getTooltipBinding().y.setVisibility(0);
                break;
            case 22:
                ((RecommendedMenuItemValueOffer) this.b).f81000a.f80736m.setVisibility(0);
                break;
            case 23:
                AppCompatImageView appCompatImageView = ((ReminderWidgetV2Item) this.b).f81745a.z;
                appCompatImageView.getClass();
                androidx.work.impl.utils.a.q(appCompatImageView, false);
                break;
            case 24:
                ((TextBanner) this.b).b.f80635i.setVisibility(0);
                break;
            case 25:
                androidx.work.impl.utils.a.q((ImageView) this.b, false);
                break;
            case 26:
                ImageView imageView = ((OfferPanelV2) this.b).getTooltipBinding().y;
                imageView.getClass();
                in.swiggy.android.nux.fragments.b.n0(imageView, false);
                break;
            default:
                ImageView imageView2 = ((OfferPanelV3) this.b).getTooltipBinding().y;
                imageView2.getClass();
                in.swiggy.android.nux.fragments.b.n0(imageView2, false);
                break;
        }
    }

    @Override // in.swiggy.android.searchcommons.g
    public boolean k(Set set) {
        set.getClass();
        if (set.isEmpty()) {
            return false;
        }
        Set setKeySet = ((HashMap) this.b).keySet();
        setKeySet.getClass();
        Set set2 = setKeySet;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return false;
        }
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            if (set.contains((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public String l(int i2, int i3, String str) {
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) this.b;
        return (str == null || str.length() == 0) ? kVar.getString(i3) : kVar.d(i2, str);
    }

    @Override // in.swiggy.android.view.overscroll.recycler.a
    public boolean m() {
        return !((RecyclerView) ((com.google.net.cronet.okhttptransport.b) this.b).f23455a).canScrollHorizontally(1);
    }

    public in.swiggy.android.rx.favorite.usecase.a n(String str, boolean z, boolean z2) {
        if (z) {
            return new in.swiggy.android.rx.favorite.usecase.a(l(in.swiggy.android.rx.favorite.usecase.d.remove_favourite_icon_with_restaurant, in.swiggy.android.rx.favorite.usecase.d.remove_favourite_icon_content_description, str), l(in.swiggy.android.rx.favorite.usecase.d.action_remove_fav_with_restaurant, in.swiggy.android.rx.favorite.usecase.d.action_remove_fav_content_description, str));
        }
        return z2 ? new in.swiggy.android.rx.favorite.usecase.a(l(in.swiggy.android.rx.favorite.usecase.d.removed_as_favorite_with_restaurant, in.swiggy.android.rx.favorite.usecase.d.removed_as_favorite, str), l(in.swiggy.android.rx.favorite.usecase.d.action_add_fav_with_restaurant, in.swiggy.android.rx.favorite.usecase.d.action_add_fav_content_description, str)) : new in.swiggy.android.rx.favorite.usecase.a(l(in.swiggy.android.rx.favorite.usecase.d.favourite_with_restaurant, in.swiggy.android.rx.favorite.usecase.d.favourite, str), l(in.swiggy.android.rx.favorite.usecase.d.action_add_fav_with_restaurant, in.swiggy.android.rx.favorite.usecase.d.action_add_fav_content_description, str));
    }

    @Override // in.swiggy.android.payment.utility.b
    public void a() {
    }

    public f(in.swiggy.android.mvvm.services.k kVar) {
        this.f53048a = 10;
        kVar.getClass();
        this.b = kVar;
    }

    public /* synthetic */ f(Object obj, int i2) {
        this.f53048a = i2;
        this.b = obj;
    }

    public f(ImmutableSet immutableSet) {
        this.f53048a = 1;
        immutableSet.getClass();
        this.b = immutableSet;
    }

    public f(in.swiggy.android.discovery.collection.b bVar) {
        this.f53048a = 9;
        bVar.getClass();
        this.b = bVar;
    }

    public f(ViewTypeConfig viewTypeConfig) {
        this.f53048a = 28;
        viewTypeConfig.getClass();
        this.b = viewTypeConfig;
    }

    public f(in.swiggy.android.commons.utils.contextservice.c cVar) {
        this.f53048a = 16;
        cVar.getClass();
        this.b = cVar;
    }

    public f(ImageView imageView) {
        this.f53048a = 25;
        imageView.getClass();
        this.b = imageView;
    }
}
