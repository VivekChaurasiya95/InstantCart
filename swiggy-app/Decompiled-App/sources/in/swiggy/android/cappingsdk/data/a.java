package in.swiggy.android.cappingsdk.data;

import androidx.recyclerview.widget.n0;
import androidx.room.u;
import androidx.room.util.e;
import androidx.room.util.f;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.searchlandingkit.db.RecentsDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends n0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f30866d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f30867e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(RecentsDatabase_Impl recentsDatabase_Impl) {
        super(3, "8771d80573c0f83050d73efad8366adf", "43375e9c293e65ca0fd185be36837869");
        this.f30867e = recentsDatabase_Impl;
    }

    @Override // androidx.recyclerview.widget.n0
    public final void a(androidx.sqlite.a aVar) {
        int i2 = this.f30866d;
        aVar.getClass();
        switch (i2) {
            case 0:
                v.k(aVar, "CREATE TABLE IF NOT EXISTS `capped_data` (`widgetId` TEXT NOT NULL, `entityType` TEXT NOT NULL, `journeyId` TEXT, `currentCount` INTEGER NOT NULL, `cappingMode` TEXT NOT NULL, `isRealtime` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `isSynced` INTEGER NOT NULL, `isDiscarded` INTEGER NOT NULL, `anyData` TEXT, `extraCol1` TEXT, `extraCol2` TEXT, `extraCol3` TEXT, PRIMARY KEY(`widgetId`))");
                v.k(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                v.k(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '3f860fcb76ea8f808d3992eaf9bbf087')");
                break;
            default:
                v.k(aVar, "CREATE TABLE IF NOT EXISTS `recent_search_items` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `query` TEXT NOT NULL, `restaurantId` TEXT NOT NULL, `businessLineId` TEXT NOT NULL, `deeplink` TEXT, `modified_at` INTEGER NOT NULL, `imageId` TEXT NOT NULL)");
                v.k(aVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_recent_search_items_query` ON `recent_search_items` (`query`)");
                v.k(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                v.k(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8771d80573c0f83050d73efad8366adf')");
                break;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final void c(androidx.sqlite.a aVar) {
        int i2 = this.f30866d;
        aVar.getClass();
        switch (i2) {
            case 0:
                v.k(aVar, "DROP TABLE IF EXISTS `capped_data`");
                break;
            default:
                v.k(aVar, "DROP TABLE IF EXISTS `recent_search_items`");
                break;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final void s(androidx.sqlite.a aVar) {
        int i2 = this.f30866d;
        aVar.getClass();
    }

    @Override // androidx.recyclerview.widget.n0
    public final void t(androidx.sqlite.a aVar) {
        int i2 = this.f30866d;
        u uVar = this.f30867e;
        aVar.getClass();
        switch (i2) {
            case 0:
                ((CappingSDKDatabase_Impl) uVar).s(aVar);
                break;
            default:
                ((RecentsDatabase_Impl) uVar).s(aVar);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final void u(androidx.sqlite.a aVar) {
        int i2 = this.f30866d;
        aVar.getClass();
    }

    @Override // androidx.recyclerview.widget.n0
    public final void v(androidx.sqlite.a aVar) {
        int i2 = this.f30866d;
        aVar.getClass();
        switch (i2) {
            case 0:
                androidx.camera.core.c.k(aVar);
                break;
            default:
                androidx.camera.core.c.k(aVar);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.n0
    public final androidx.room.v w(androidx.sqlite.a aVar) {
        int i2 = this.f30866d;
        aVar.getClass();
        switch (i2) {
            case 0:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("widgetId", new androidx.room.util.c(1, 1, "widgetId", "TEXT", null, true));
                linkedHashMap.put("entityType", new androidx.room.util.c(0, 1, "entityType", "TEXT", null, true));
                linkedHashMap.put("journeyId", new androidx.room.util.c(0, 1, "journeyId", "TEXT", null, false));
                linkedHashMap.put("currentCount", new androidx.room.util.c(0, 1, "currentCount", "INTEGER", null, true));
                linkedHashMap.put("cappingMode", new androidx.room.util.c(0, 1, "cappingMode", "TEXT", null, true));
                linkedHashMap.put("isRealtime", new androidx.room.util.c(0, 1, "isRealtime", "INTEGER", null, true));
                linkedHashMap.put("timestamp", new androidx.room.util.c(0, 1, "timestamp", "INTEGER", null, true));
                linkedHashMap.put("isSynced", new androidx.room.util.c(0, 1, "isSynced", "INTEGER", null, true));
                linkedHashMap.put("isDiscarded", new androidx.room.util.c(0, 1, "isDiscarded", "INTEGER", null, true));
                linkedHashMap.put("anyData", new androidx.room.util.c(0, 1, "anyData", "TEXT", null, false));
                linkedHashMap.put("extraCol1", new androidx.room.util.c(0, 1, "extraCol1", "TEXT", null, false));
                linkedHashMap.put("extraCol2", new androidx.room.util.c(0, 1, "extraCol2", "TEXT", null, false));
                linkedHashMap.put("extraCol3", new androidx.room.util.c(0, 1, "extraCol3", "TEXT", null, false));
                f fVar = new f("capped_data", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                f fVarG = com.bumptech.glide.f.G(aVar, "capped_data");
                if (fVar.equals(fVarG)) {
                    return new androidx.room.v(true, null, 0);
                }
                return new androidx.room.v(false, "capped_data(in.swiggy.android.cappingsdk.data.entity.CappedDataEntity).\n Expected:\n" + fVar + "\n Found:\n" + fVarG, 0);
            default:
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("id", new androidx.room.util.c(1, 1, "id", "INTEGER", null, false));
                linkedHashMap2.put("query", new androidx.room.util.c(0, 1, "query", "TEXT", null, true));
                linkedHashMap2.put(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, new androidx.room.util.c(0, 1, DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "TEXT", null, true));
                linkedHashMap2.put("businessLineId", new androidx.room.util.c(0, 1, "businessLineId", "TEXT", null, true));
                linkedHashMap2.put("deeplink", new androidx.room.util.c(0, 1, "deeplink", "TEXT", null, false));
                linkedHashMap2.put("modified_at", new androidx.room.util.c(0, 1, "modified_at", "INTEGER", null, true));
                linkedHashMap2.put("imageId", new androidx.room.util.c(0, 1, "imageId", "TEXT", null, true));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new e("index_recent_search_items_query", true, z.c("query"), z.c("ASC")));
                f fVar2 = new f("recent_search_items", linkedHashMap2, linkedHashSet, linkedHashSet2);
                f fVarG2 = com.bumptech.glide.f.G(aVar, "recent_search_items");
                if (fVar2.equals(fVarG2)) {
                    return new androidx.room.v(true, null, 0);
                }
                return new androidx.room.v(false, "recent_search_items(in.swiggy.android.searchlandingkit.db.RecentsEntity).\n Expected:\n" + fVar2 + "\n Found:\n" + fVarG2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(CappingSDKDatabase_Impl cappingSDKDatabase_Impl) {
        super(1, "3f860fcb76ea8f808d3992eaf9bbf087", "2382dbf3c2fe683478b4799f2281d971");
        this.f30867e = cappingSDKDatabase_Impl;
    }
}
