package androidx.work.impl.model;

/* JADX INFO: loaded from: classes.dex */
public final class b extends androidx.compose.runtime.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12619d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(androidx.room.u uVar, int i2) {
        super(uVar);
        this.f12619d = i2;
    }

    @Override // androidx.compose.runtime.a
    public final String m() {
        switch (this.f12619d) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
            case 5:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public final void r(androidx.sqlite.db.framework.h hVar, Object obj) {
        switch (this.f12619d) {
            case 0:
                a aVar = (a) obj;
                hVar.n0(1, aVar.b());
                hVar.n0(2, aVar.a());
                break;
            case 1:
                d dVar = (d) obj;
                hVar.n0(1, dVar.f12621a);
                hVar.b(2, dVar.b.longValue());
                break;
            case 2:
                h hVar2 = (h) obj;
                hVar.n0(1, hVar2.f12626a);
                hVar.b(2, hVar2.b);
                hVar.b(3, hVar2.f12627c);
                break;
            case 3:
                l lVar = (l) obj;
                hVar.n0(1, lVar.f12633a);
                hVar.n0(2, lVar.b);
                break;
            case 4:
                n nVar = (n) obj;
                hVar.n0(1, nVar.b());
                androidx.work.g gVarA = nVar.a();
                androidx.work.g gVar = androidx.work.g.b;
                hVar.G0(2, com.bumptech.glide.e.V(gVarA));
                break;
            case 5:
                s sVar = (s) obj;
                hVar.n0(1, sVar.f12654a);
                hVar.b(2, com.facebook.internal.x.H0(sVar.b));
                hVar.n0(3, sVar.f12655c);
                hVar.n0(4, sVar.f12656d);
                androidx.work.g gVar2 = sVar.f12657e;
                androidx.work.g gVar3 = androidx.work.g.b;
                hVar.G0(5, com.bumptech.glide.e.V(gVar2));
                hVar.G0(6, com.bumptech.glide.e.V(sVar.f12658f));
                hVar.b(7, sVar.f12659g);
                hVar.b(8, sVar.f12660h);
                hVar.b(9, sVar.f12661i);
                hVar.b(10, sVar.f12663k);
                hVar.b(11, com.facebook.internal.x.n(sVar.f12664l));
                hVar.b(12, sVar.f12665m);
                hVar.b(13, sVar.n);
                hVar.b(14, sVar.o);
                hVar.b(15, sVar.p);
                hVar.b(16, sVar.q ? 1L : 0L);
                hVar.b(17, com.facebook.internal.x.s0(sVar.r));
                hVar.b(18, sVar.s);
                hVar.b(19, sVar.t);
                hVar.b(20, sVar.u);
                hVar.b(21, sVar.v);
                hVar.b(22, sVar.w);
                String str = sVar.x;
                if (str == null) {
                    hVar.i(23);
                } else {
                    hVar.n0(23, str);
                }
                androidx.work.e eVar = sVar.f12662j;
                hVar.b(24, com.facebook.internal.x.r0(eVar.f12378a));
                hVar.G0(25, com.facebook.internal.x.Q(eVar.b));
                hVar.b(26, eVar.f12379c ? 1L : 0L);
                hVar.b(27, eVar.f12380d ? 1L : 0L);
                hVar.b(28, eVar.f12381e ? 1L : 0L);
                hVar.b(29, eVar.f12382f ? 1L : 0L);
                hVar.b(30, eVar.f12383g);
                hVar.b(31, eVar.f12384h);
                hVar.G0(32, com.facebook.internal.x.E0(eVar.f12385i));
                break;
            default:
                y yVar = (y) obj;
                hVar.n0(1, yVar.f12683a);
                hVar.n0(2, yVar.b);
                break;
        }
    }

    public final void s(Object obj) {
        androidx.sqlite.db.framework.h hVarG = g();
        try {
            r(hVarG, obj);
            hVarG.b.executeInsert();
        } finally {
            p(hVarG);
        }
    }
}
