package androidx.work.impl.model;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkDatabase_Impl f12625a;

    public /* synthetic */ g(WorkDatabase_Impl workDatabase_Impl) {
        this.f12625a = workDatabase_Impl;
    }

    public static void c(androidx.sqlite.db.framework.b bVar) {
        SQLiteDatabase sQLiteDatabase = bVar.f12000a;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
    }

    public static androidx.room.v d(androidx.sqlite.db.framework.b bVar) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new androidx.room.util.c(1, 1, "work_spec_id", "TEXT", null, true));
        map.put("prerequisite_id", new androidx.room.util.c(2, 1, "prerequisite_id", "TEXT", null, true));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new androidx.room.util.d(Arrays.asList("work_spec_id"), Arrays.asList("id"), "WorkSpec", "CASCADE", "CASCADE"));
        hashSet.add(new androidx.room.util.d(Arrays.asList("prerequisite_id"), Arrays.asList("id"), "WorkSpec", "CASCADE", "CASCADE"));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new androidx.room.util.e("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        hashSet2.add(new androidx.room.util.e("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id"), Arrays.asList("ASC")));
        androidx.room.util.f fVar = new androidx.room.util.f("Dependency", map, hashSet, hashSet2);
        androidx.room.util.f fVarA = androidx.room.util.f.a(bVar, "Dependency");
        if (!fVar.equals(fVarA)) {
            return new androidx.room.v(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + fVar + "\n Found:\n" + fVarA, 1);
        }
        HashMap map2 = new HashMap(32);
        map2.put("id", new androidx.room.util.c(1, 1, "id", "TEXT", null, true));
        map2.put("state", new androidx.room.util.c(0, 1, "state", "INTEGER", null, true));
        map2.put("worker_class_name", new androidx.room.util.c(0, 1, "worker_class_name", "TEXT", null, true));
        map2.put("input_merger_class_name", new androidx.room.util.c(0, 1, "input_merger_class_name", "TEXT", null, true));
        map2.put("input", new androidx.room.util.c(0, 1, "input", "BLOB", null, true));
        map2.put("output", new androidx.room.util.c(0, 1, "output", "BLOB", null, true));
        map2.put("initial_delay", new androidx.room.util.c(0, 1, "initial_delay", "INTEGER", null, true));
        map2.put("interval_duration", new androidx.room.util.c(0, 1, "interval_duration", "INTEGER", null, true));
        map2.put("flex_duration", new androidx.room.util.c(0, 1, "flex_duration", "INTEGER", null, true));
        map2.put("run_attempt_count", new androidx.room.util.c(0, 1, "run_attempt_count", "INTEGER", null, true));
        map2.put("backoff_policy", new androidx.room.util.c(0, 1, "backoff_policy", "INTEGER", null, true));
        map2.put("backoff_delay_duration", new androidx.room.util.c(0, 1, "backoff_delay_duration", "INTEGER", null, true));
        map2.put("last_enqueue_time", new androidx.room.util.c(0, 1, "last_enqueue_time", "INTEGER", "-1", true));
        map2.put("minimum_retention_duration", new androidx.room.util.c(0, 1, "minimum_retention_duration", "INTEGER", null, true));
        map2.put("schedule_requested_at", new androidx.room.util.c(0, 1, "schedule_requested_at", "INTEGER", null, true));
        map2.put("run_in_foreground", new androidx.room.util.c(0, 1, "run_in_foreground", "INTEGER", null, true));
        map2.put("out_of_quota_policy", new androidx.room.util.c(0, 1, "out_of_quota_policy", "INTEGER", null, true));
        map2.put("period_count", new androidx.room.util.c(0, 1, "period_count", "INTEGER", "0", true));
        map2.put("generation", new androidx.room.util.c(0, 1, "generation", "INTEGER", "0", true));
        map2.put("next_schedule_time_override", new androidx.room.util.c(0, 1, "next_schedule_time_override", "INTEGER", "9223372036854775807", true));
        map2.put("next_schedule_time_override_generation", new androidx.room.util.c(0, 1, "next_schedule_time_override_generation", "INTEGER", "0", true));
        map2.put("stop_reason", new androidx.room.util.c(0, 1, "stop_reason", "INTEGER", "-256", true));
        map2.put("trace_tag", new androidx.room.util.c(0, 1, "trace_tag", "TEXT", null, false));
        map2.put("required_network_type", new androidx.room.util.c(0, 1, "required_network_type", "INTEGER", null, true));
        map2.put("required_network_request", new androidx.room.util.c(0, 1, "required_network_request", "BLOB", "x''", true));
        map2.put("requires_charging", new androidx.room.util.c(0, 1, "requires_charging", "INTEGER", null, true));
        map2.put("requires_device_idle", new androidx.room.util.c(0, 1, "requires_device_idle", "INTEGER", null, true));
        map2.put("requires_battery_not_low", new androidx.room.util.c(0, 1, "requires_battery_not_low", "INTEGER", null, true));
        map2.put("requires_storage_not_low", new androidx.room.util.c(0, 1, "requires_storage_not_low", "INTEGER", null, true));
        map2.put("trigger_content_update_delay", new androidx.room.util.c(0, 1, "trigger_content_update_delay", "INTEGER", null, true));
        map2.put("trigger_max_content_delay", new androidx.room.util.c(0, 1, "trigger_max_content_delay", "INTEGER", null, true));
        map2.put("content_uri_triggers", new androidx.room.util.c(0, 1, "content_uri_triggers", "BLOB", null, true));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new androidx.room.util.e("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at"), Arrays.asList("ASC")));
        hashSet4.add(new androidx.room.util.e("index_WorkSpec_last_enqueue_time", false, Arrays.asList("last_enqueue_time"), Arrays.asList("ASC")));
        androidx.room.util.f fVar2 = new androidx.room.util.f("WorkSpec", map2, hashSet3, hashSet4);
        androidx.room.util.f fVarA2 = androidx.room.util.f.a(bVar, "WorkSpec");
        if (!fVar2.equals(fVarA2)) {
            return new androidx.room.v(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + fVar2 + "\n Found:\n" + fVarA2, 1);
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new androidx.room.util.c(1, 1, "tag", "TEXT", null, true));
        map3.put("work_spec_id", new androidx.room.util.c(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new androidx.room.util.d(Arrays.asList("work_spec_id"), Arrays.asList("id"), "WorkSpec", "CASCADE", "CASCADE"));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new androidx.room.util.e("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        androidx.room.util.f fVar3 = new androidx.room.util.f("WorkTag", map3, hashSet5, hashSet6);
        androidx.room.util.f fVarA3 = androidx.room.util.f.a(bVar, "WorkTag");
        if (!fVar3.equals(fVarA3)) {
            return new androidx.room.v(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + fVar3 + "\n Found:\n" + fVarA3, 1);
        }
        HashMap map4 = new HashMap(3);
        map4.put("work_spec_id", new androidx.room.util.c(1, 1, "work_spec_id", "TEXT", null, true));
        map4.put("generation", new androidx.room.util.c(2, 1, "generation", "INTEGER", "0", true));
        map4.put("system_id", new androidx.room.util.c(0, 1, "system_id", "INTEGER", null, true));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new androidx.room.util.d(Arrays.asList("work_spec_id"), Arrays.asList("id"), "WorkSpec", "CASCADE", "CASCADE"));
        androidx.room.util.f fVar4 = new androidx.room.util.f("SystemIdInfo", map4, hashSet7, new HashSet(0));
        androidx.room.util.f fVarA4 = androidx.room.util.f.a(bVar, "SystemIdInfo");
        if (!fVar4.equals(fVarA4)) {
            return new androidx.room.v(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + fVar4 + "\n Found:\n" + fVarA4, 1);
        }
        HashMap map5 = new HashMap(2);
        map5.put("name", new androidx.room.util.c(1, 1, "name", "TEXT", null, true));
        map5.put("work_spec_id", new androidx.room.util.c(2, 1, "work_spec_id", "TEXT", null, true));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new androidx.room.util.d(Arrays.asList("work_spec_id"), Arrays.asList("id"), "WorkSpec", "CASCADE", "CASCADE"));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new androidx.room.util.e("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id"), Arrays.asList("ASC")));
        androidx.room.util.f fVar5 = new androidx.room.util.f("WorkName", map5, hashSet8, hashSet9);
        androidx.room.util.f fVarA5 = androidx.room.util.f.a(bVar, "WorkName");
        if (!fVar5.equals(fVarA5)) {
            return new androidx.room.v(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + fVar5 + "\n Found:\n" + fVarA5, 1);
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new androidx.room.util.c(1, 1, "work_spec_id", "TEXT", null, true));
        map6.put("progress", new androidx.room.util.c(0, 1, "progress", "BLOB", null, true));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new androidx.room.util.d(Arrays.asList("work_spec_id"), Arrays.asList("id"), "WorkSpec", "CASCADE", "CASCADE"));
        androidx.room.util.f fVar6 = new androidx.room.util.f("WorkProgress", map6, hashSet10, new HashSet(0));
        androidx.room.util.f fVarA6 = androidx.room.util.f.a(bVar, "WorkProgress");
        if (!fVar6.equals(fVarA6)) {
            return new androidx.room.v(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + fVar6 + "\n Found:\n" + fVarA6, 1);
        }
        HashMap map7 = new HashMap(2);
        map7.put(PayU3DS2Constants.KEY, new androidx.room.util.c(1, 1, PayU3DS2Constants.KEY, "TEXT", null, true));
        map7.put("long_value", new androidx.room.util.c(0, 1, "long_value", "INTEGER", null, false));
        androidx.room.util.f fVar7 = new androidx.room.util.f("Preference", map7, new HashSet(0), new HashSet(0));
        androidx.room.util.f fVarA7 = androidx.room.util.f.a(bVar, "Preference");
        if (fVar7.equals(fVarA7)) {
            return new androidx.room.v(true, null, 1);
        }
        return new androidx.room.v(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + fVar7 + "\n Found:\n" + fVarA7, 1);
    }

    public void a(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            coil3.network.g.S(map, new f(this, 1));
            return;
        }
        StringBuilder sbI = coil3.svg.internal.a.I();
        sbI.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        coil3.svg.internal.a.f(size, sbI);
        sbI.append(")");
        androidx.room.x xVarA = androidx.room.x.a(size, sbI.toString());
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            xVarA.n0(i2, (String) it.next());
            i2++;
        }
        Cursor cursorG = androidx.room.util.a.g(this.f12625a, xVarA, false);
        try {
            int iS = com.facebook.appevents.cloudbridge.c.s(cursorG, "work_spec_id");
            if (iS == -1) {
                cursorG.close();
                return;
            }
            while (cursorG.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorG.getString(iS));
                if (arrayList != null) {
                    byte[] blob = cursorG.getBlob(0);
                    androidx.work.g gVar = androidx.work.g.b;
                    arrayList.add(com.bumptech.glide.e.j(blob));
                }
            }
            cursorG.close();
        } catch (Throwable th) {
            cursorG.close();
            throw th;
        }
    }

    public void b(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            coil3.network.g.S(map, new f(this, 0));
            return;
        }
        StringBuilder sbI = coil3.svg.internal.a.I();
        sbI.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        coil3.svg.internal.a.f(size, sbI);
        sbI.append(")");
        androidx.room.x xVarA = androidx.room.x.a(size, sbI.toString());
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            xVarA.n0(i2, (String) it.next());
            i2++;
        }
        Cursor cursorG = androidx.room.util.a.g(this.f12625a, xVarA, false);
        try {
            int iS = com.facebook.appevents.cloudbridge.c.s(cursorG, "work_spec_id");
            if (iS == -1) {
                cursorG.close();
                return;
            }
            while (cursorG.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorG.getString(iS));
                if (arrayList != null) {
                    arrayList.add(cursorG.getString(0));
                }
            }
            cursorG.close();
        } catch (Throwable th) {
            cursorG.close();
            throw th;
        }
    }
}
