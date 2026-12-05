package in.swiggy.android.track.v4.data.toolbarwidget.transformer;

import com.swiggy.gandalf.widgets.v2.LinearGradient;
import com.swiggy.gandalf.widgets.v2.TrackToolbarWidget;
import in.swiggy.android.tejas.commons.gradient.d;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.track.v4.data.toolbarwidget.model.b;
import in.swiggy.android.track.v4.data.toolbarwidget.model.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f66693a;
    public final in.swiggy.android.track.v4.data.actionableinfo.transformer.a b;

    public a(d dVar, in.swiggy.android.track.v4.data.actionableinfo.transformer.a aVar) {
        this.f66693a = dVar;
        this.b = aVar;
    }

    public final b a(TrackToolbarWidget.HamburgerMenu hamburgerMenu) {
        return new b((List) this.b.transform(hamburgerMenu.getAction_item()), hamburgerMenu.getSeparator_color(), hamburgerMenu.getBackground_color(), hamburgerMenu.getImage_id(), hamburgerMenu.getDark_mode_image_id());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TrackToolbarWidget trackToolbarWidget = (TrackToolbarWidget) obj;
        trackToolbarWidget.getClass();
        if (trackToolbarWidget.equals(new TrackToolbarWidget(null, null, null, null, false, null, null, null, null, null, null, null, null, null, null, 32767, null))) {
            return null;
        }
        String status_bar_color = trackToolbarWidget.getStatus_bar_color();
        LinearGradient toolbar_gradient = trackToolbarWidget.getToolbar_gradient();
        if (toolbar_gradient == null) {
            toolbar_gradient = new LinearGradient(null, null, null, null, 15, null);
        }
        in.swiggy.android.tejas.commons.gradient.b bVar = (in.swiggy.android.tejas.commons.gradient.b) this.f66693a.transform(toolbar_gradient);
        String title = trackToolbarWidget.getTitle();
        String sub_title = trackToolbarWidget.getSub_title();
        boolean is_dark_theme = trackToolbarWidget.getIs_dark_theme();
        TrackToolbarWidget.HamburgerMenu hamburger_menu = trackToolbarWidget.getHamburger_menu();
        if (hamburger_menu == null) {
            hamburger_menu = new TrackToolbarWidget.HamburgerMenu(null, null, null, null, null, null, 63, null);
        }
        b bVarA = a(hamburger_menu);
        List<String> order_ids = trackToolbarWidget.getOrder_ids();
        String order_id = trackToolbarWidget.getOrder_id();
        TrackToolbarWidget.ToolTip tool_tip = trackToolbarWidget.getTool_tip();
        in.swiggy.android.track.v4.data.toolbarwidget.model.a aVar = new in.swiggy.android.track.v4.data.toolbarwidget.model.a(tool_tip != null ? tool_tip.getImage_id() : null, tool_tip != null ? tool_tip.getStatus_message() : null);
        List<TrackToolbarWidget.Order> live_orders = trackToolbarWidget.getLive_orders();
        ArrayList arrayList = new ArrayList(b0.q(live_orders, 10));
        for (TrackToolbarWidget.Order order : live_orders) {
            String order_id2 = order.getOrder_id();
            String restaurant_name = order.getRestaurant_name();
            TrackToolbarWidget.HamburgerMenu hamburger_menu2 = order.getHamburger_menu();
            arrayList.add(new in.swiggy.android.track.v4.data.toolbarwidget.model.c(order_id2, restaurant_name, a(hamburger_menu2 == null ? new TrackToolbarWidget.HamburgerMenu(null, null, null, null, null, null, 63, null) : hamburger_menu2), order.getHeader_(), order.getTracking_id()));
        }
        String header_image_url = trackToolbarWidget.getHeader_image_url();
        return new e(new in.swiggy.android.track.v4.data.toolbarwidget.model.d(status_bar_color, bVar, title, sub_title, is_dark_theme, bVarA, order_ids, order_id, aVar, arrayList, header_image_url.length() > 0 ? header_image_url : null));
    }
}
