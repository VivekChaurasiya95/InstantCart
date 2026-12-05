package androidx.work.impl.model;

import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes.dex */
public final class i extends androidx.compose.runtime.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f12628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(androidx.room.u uVar, int i2) {
        super(uVar);
        this.f12628d = i2;
    }

    @Override // androidx.compose.runtime.a
    public final String m() {
        switch (this.f12628d) {
            case 0:
                return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
            case 1:
                return "DELETE FROM SystemIdInfo where work_spec_id=?";
            case 2:
                return "DELETE from WorkProgress where work_spec_id=?";
            case 3:
                return "DELETE FROM WorkProgress";
            case 4:
                return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
            case 5:
                return "UPDATE workspec SET next_schedule_time_override=? WHERE id=?";
            case 6:
                return "UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)";
            case 7:
                return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
            case 8:
                return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
            case 9:
                return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
            case 10:
                return "UPDATE workspec SET generation=generation+1 WHERE id=?";
            case 11:
                return "UPDATE workspec SET stop_reason=? WHERE id=?";
            case 12:
                return "UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`trace_tag` = ?,`required_network_type` = ?,`required_network_request` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?";
            case 13:
                return "DELETE FROM workspec WHERE id=?";
            case 14:
                return "UPDATE workspec SET state=? WHERE id=?";
            case 15:
                return "UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?";
            case 16:
                return "UPDATE workspec SET period_count=period_count+1 WHERE id=?";
            case 17:
                return "UPDATE workspec SET output=? WHERE id=?";
            case 18:
                return "UPDATE workspec SET last_enqueue_time=? WHERE id=?";
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
            default:
                return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public void r(androidx.sqlite.db.framework.h hVar, Object obj) {
        s sVar = (s) obj;
        String str = sVar.f12654a;
        hVar.n0(1, str);
        hVar.b(2, com.facebook.internal.x.H0(sVar.b));
        hVar.n0(3, sVar.f12655c);
        hVar.n0(4, sVar.f12656d);
        androidx.work.g gVar = sVar.f12657e;
        androidx.work.g gVar2 = androidx.work.g.b;
        hVar.G0(5, com.bumptech.glide.e.V(gVar));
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
        String str2 = sVar.x;
        if (str2 == null) {
            hVar.i(23);
        } else {
            hVar.n0(23, str2);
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
        hVar.n0(33, str);
    }
}
