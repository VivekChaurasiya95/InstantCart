package in.swiggy.android.cappingsdk.data.dao;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends androidx.room.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30872a = 0;

    public /* synthetic */ c() {
    }

    @Override // androidx.room.b
    public final void a(androidx.sqlite.c cVar, Object obj) {
        switch (this.f30872a) {
            case 0:
                in.swiggy.android.cappingsdk.data.entity.a aVar = (in.swiggy.android.cappingsdk.data.entity.a) obj;
                cVar.getClass();
                cVar.y(1, aVar.f30874a);
                cVar.y(2, aVar.b);
                String str = aVar.f30875c;
                if (str == null) {
                    cVar.i(3);
                } else {
                    cVar.y(3, str);
                }
                cVar.b(4, aVar.f30876d);
                cVar.y(5, aVar.f30877e);
                cVar.b(6, aVar.f30878f ? 1L : 0L);
                cVar.b(7, aVar.f30879g);
                cVar.b(8, aVar.f30880h ? 1L : 0L);
                cVar.b(9, aVar.f30881i ? 1L : 0L);
                String str2 = aVar.f30882j;
                if (str2 == null) {
                    cVar.i(10);
                } else {
                    cVar.y(10, str2);
                }
                String str3 = aVar.f30883k;
                if (str3 == null) {
                    cVar.i(11);
                } else {
                    cVar.y(11, str3);
                }
                String str4 = aVar.f30884l;
                if (str4 == null) {
                    cVar.i(12);
                } else {
                    cVar.y(12, str4);
                }
                String str5 = aVar.f30885m;
                if (str5 != null) {
                    cVar.y(13, str5);
                } else {
                    cVar.i(13);
                }
                break;
            default:
                in.swiggy.android.searchlandingkit.db.d dVar = (in.swiggy.android.searchlandingkit.db.d) obj;
                cVar.getClass();
                Integer num = dVar.f63788a;
                if (num == null) {
                    cVar.i(1);
                } else {
                    cVar.b(1, num.intValue());
                }
                cVar.y(2, dVar.b);
                cVar.y(3, dVar.f63789c);
                cVar.y(4, dVar.f63790d);
                String str6 = dVar.f63791e;
                if (str6 == null) {
                    cVar.i(5);
                } else {
                    cVar.y(5, str6);
                }
                cVar.b(6, dVar.f63792f.getTime());
                cVar.y(7, dVar.f63793g);
                break;
        }
    }

    @Override // androidx.room.b
    public final String c() {
        switch (this.f30872a) {
            case 0:
                return "INSERT OR REPLACE INTO `capped_data` (`widgetId`,`entityType`,`journeyId`,`currentCount`,`cappingMode`,`isRealtime`,`timestamp`,`isSynced`,`isDiscarded`,`anyData`,`extraCol1`,`extraCol2`,`extraCol3`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR REPLACE INTO `recent_search_items` (`id`,`query`,`restaurantId`,`businessLineId`,`deeplink`,`modified_at`,`imageId`) VALUES (?,?,?,?,?,?,?)";
        }
    }

    public c(in.swiggy.android.searchlandingkit.db.a aVar) {
    }
}
