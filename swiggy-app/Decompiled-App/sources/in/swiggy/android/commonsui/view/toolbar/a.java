package in.swiggy.android.commonsui.view.toolbar;

import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.foundation.text.contextmenu.internal.y;
import com.google.android.exoplayer2.ui.b0;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public interface a {
    default void O(int i2, Map map) {
        View actionView;
        Menu menu;
        Menu menu2;
        map.getClass();
        AdvancedToolbar s = getS();
        if (s != null && (menu2 = s.getMenu()) != null) {
            menu2.clear();
        }
        AdvancedToolbar s2 = getS();
        if (s2 != null) {
            s2.m(i2);
        }
        for (Map.Entry entry : map.entrySet()) {
            AdvancedToolbar s3 = getS();
            MenuItem menuItemFindItem = (s3 == null || (menu = s3.getMenu()) == null) ? null : menu.findItem(((Number) entry.getKey()).intValue());
            if (menuItemFindItem != null) {
                menuItemFindItem.setOnMenuItemClickListener(new y(entry, 1));
            }
            if (menuItemFindItem != null && (actionView = menuItemFindItem.getActionView()) != null) {
                actionView.setOnClickListener(new b0(entry, 12));
            }
        }
    }

    /* JADX INFO: renamed from: U */
    AdvancedToolbar getS();

    default void k1(Function0 function0) {
        AdvancedToolbar s = getS();
        if (s != null) {
            s.setNavigationOnClickListener(new in.swiggy.android.commonsui.view.errorview.a(4, function0));
        }
    }
}
