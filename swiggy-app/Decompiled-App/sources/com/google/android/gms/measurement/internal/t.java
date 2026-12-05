package com.google.android.gms.measurement.internal;

import com.newrelic.agent.android.util.Streams;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class t {
    public static final a0 A;
    public static final a0 A0;
    public static final a0 B;
    public static final a0 B0;
    public static final a0 C;
    public static final a0 C0;
    public static final a0 D;
    public static final a0 D0;
    public static final a0 E;
    public static final a0 E0;
    public static final a0 F;
    public static final a0 F0;
    public static final a0 G;
    public static final a0 G0;
    public static final a0 H;
    public static final a0 H0;
    public static final a0 I;
    public static final a0 I0;
    public static final a0 J;
    public static final a0 J0;
    public static final a0 K;
    public static final a0 K0;
    public static final a0 L;
    public static final a0 L0;
    public static final a0 M;
    public static final a0 M0;
    public static final a0 N;
    public static final a0 N0;
    public static final a0 O;
    public static final a0 O0;
    public static final a0 P;
    public static final a0 P0;
    public static final a0 Q;
    public static final a0 Q0;
    public static final a0 R;
    public static final a0 R0;
    public static final a0 S;
    public static final a0 S0;
    public static final a0 T;
    public static final a0 T0;
    public static final a0 U;
    public static final a0 U0;
    public static final a0 V;
    public static final a0 V0;
    public static final a0 W;
    public static final a0 W0;
    public static final a0 X;
    public static final a0 X0;
    public static final a0 Y;
    public static final a0 Y0;
    public static final a0 Z;
    public static final a0 Z0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f21622a = Collections.synchronizedList(new ArrayList());
    public static final a0 a0;
    public static final a0 a1;
    public static final a0 b;
    public static final a0 b0;
    public static final a0 b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a0 f21623c;
    public static final a0 c0;
    public static final a0 c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a0 f21624d;
    public static final a0 d0;
    public static final a0 d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a0 f21625e;
    public static final a0 e0;
    public static final a0 e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a0 f21626f;
    public static final a0 f0;
    public static final a0 f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a0 f21627g;
    public static final a0 g0;
    public static final a0 g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a0 f21628h;
    public static final a0 h0;
    public static final a0 h1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a0 f21629i;
    public static final a0 i0;
    public static final a0 i1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a0 f21630j;
    public static final a0 j0;
    public static final a0 j1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a0 f21631k;
    public static final a0 k0;
    public static final a0 k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a0 f21632l;
    public static final a0 l0;
    public static final a0 l1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a0 f21633m;
    public static final a0 m0;
    public static final a0 m1;
    public static final a0 n;
    public static final a0 n0;
    public static final a0 o;
    public static final a0 o0;
    public static final a0 p;
    public static final a0 p0;
    public static final a0 q;
    public static final a0 q0;
    public static final a0 r;
    public static final a0 r0;
    public static final a0 s;
    public static final a0 s0;
    public static final a0 t;
    public static final a0 t0;
    public static final a0 u;
    public static final a0 u0;
    public static final a0 v;
    public static final a0 v0;
    public static final a0 w;
    public static final a0 w0;
    public static final a0 x;
    public static final a0 x0;
    public static final a0 y;
    public static final a0 y0;
    public static final a0 z;
    public static final a0 z0;

    static {
        Collections.synchronizedSet(new HashSet());
        int i2 = 4;
        int i3 = 0;
        b = a("measurement.ad_id_cache_time", 10000L, new com.google.android.gms.ads.internal.client.o(i2), false);
        int i4 = 16;
        f21623c = a("measurement.app_uninstalled_additional_ad_id_cache_time", 3600000L, new com.google.android.gms.ads.internal.client.m(i4), false);
        int i5 = 20;
        f21624d = a("measurement.monitoring.sample_period_millis", 86400000L, new com.google.android.gms.ads.internal.client.m(i5), false);
        int i6 = 25;
        f21625e = a("measurement.config.cache_time", 86400000L, new com.google.android.gms.ads.internal.client.m(i6), false);
        int i7 = 29;
        f21626f = a("measurement.config.url_scheme", "https", new com.google.android.gms.ads.internal.client.m(i7), false);
        int i8 = 3;
        f21627g = a("measurement.config.url_authority", "app-measurement.com", new w(i8), false);
        int i9 = 7;
        f21628h = a("measurement.upload.max_bundles", 100, new w(i9), false);
        Integer numValueOf = Integer.valueOf(Streams.DEFAULT_BUFFER_SIZE);
        int i10 = 11;
        f21629i = a("measurement.upload.max_batch_size", numValueOf, new w(i10), false);
        int i11 = 6;
        f21630j = a("measurement.upload.max_bundle_size", numValueOf, new com.google.android.gms.ads.internal.client.m(i11), false);
        int i12 = 10;
        f21631k = a("measurement.upload.max_events_per_bundle", 1000, new com.google.android.gms.ads.internal.client.m(i12), false);
        f21632l = a("measurement.upload.max_events_per_day", 100000, new com.google.android.gms.ads.internal.client.m(i10), false);
        int i13 = 13;
        f21633m = a("measurement.upload.max_error_events_per_day", 1000, new com.google.android.gms.ads.internal.client.k(i13), false);
        n = a("measurement.upload.max_public_events_per_day", 50000, new com.google.android.gms.ads.internal.client.o(i13), false);
        int i14 = 14;
        o = a("measurement.upload.max_conversions_per_day", 10000, new com.google.android.gms.ads.internal.client.o(i14), false);
        p = a("measurement.upload.max_realtime_events_per_day", 10, new com.google.android.gms.ads.internal.client.m(i14), false);
        int i15 = 15;
        q = a("measurement.store.max_stored_events_per_app", 100000, new com.google.android.gms.ads.internal.client.m(i15), false);
        r = a("measurement.upload.url", "https://app-measurement.com/a", new com.google.android.gms.ads.internal.client.k(i15), false);
        s = a("measurement.sgtm.google_signal.url", "https://app-measurement.com/s", new com.google.android.gms.ads.internal.client.k(i4), false);
        t = a("measurement.upload.backoff_period", 43200000L, new com.google.android.gms.ads.internal.client.o(i15), false);
        a("measurement.upload.window_interval", 3600000L, new com.google.android.gms.ads.internal.client.o(i4), false);
        int i16 = 17;
        u = a("measurement.upload.interval", 3600000L, new com.google.android.gms.ads.internal.client.m(i16), false);
        int i17 = 18;
        v = a("measurement.upload.realtime_upload_interval", 10000L, new com.google.android.gms.ads.internal.client.k(i17), false);
        w = a("measurement.upload.debug_upload_interval", 1000L, new com.google.android.gms.ads.internal.client.o(i16), false);
        x = a("measurement.upload.minimum_delay", 500L, new com.google.android.gms.ads.internal.client.o(i17), false);
        y = a("measurement.alarm_manager.minimum_interval", 60000L, new com.google.android.gms.ads.internal.client.m(i17), false);
        z = a("measurement.upload.stale_data_deletion_interval", 86400000L, new com.google.android.gms.ads.internal.client.m(19), false);
        A = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, new com.google.android.gms.ads.internal.client.k(19), false);
        B = a("measurement.upload.initial_upload_delay_time", 15000L, new com.google.android.gms.ads.internal.client.k(i5), false);
        C = a("measurement.upload.retry_time", 1800000L, new com.google.android.gms.ads.internal.client.o(19), false);
        D = a("measurement.upload.retry_count", 6, new com.google.android.gms.ads.internal.client.o(i5), false);
        E = a("measurement.upload.max_queue_time", 2419200000L, new com.google.android.gms.ads.internal.client.k(21), false);
        F = a("measurement.upload.google_sginal_max_queue_time", 300000L, new com.google.android.gms.ads.internal.client.k(22), false);
        G = a("measurement.lifetimevalue.max_currency_tracked", 4, new com.google.android.gms.ads.internal.client.o(21), false);
        H = a("measurement.audience.filter_result_max_count", 200, new com.google.android.gms.ads.internal.client.o(22), false);
        I = a("measurement.upload.max_public_user_properties", 25, null, false);
        J = a("measurement.upload.max_event_name_cardinality", 500, null, false);
        K = a("measurement.upload.max_public_event_params", 25, null, false);
        L = a("measurement.service_client.idle_disconnect_millis", 5000L, new com.google.android.gms.ads.internal.client.m(22), false);
        Boolean bool = Boolean.FALSE;
        M = a("measurement.test.boolean_flag", bool, new com.google.android.gms.ads.internal.client.m(23), false);
        N = a("measurement.test.string_flag", "---", new com.google.android.gms.ads.internal.client.k(23), false);
        O = a("measurement.test.long_flag", -1L, new com.google.android.gms.ads.internal.client.k(24), false);
        int i18 = 1;
        a("measurement.test.cached_long_flag", -1L, new com.google.android.gms.ads.internal.client.o(23), true);
        P = a("measurement.test.int_flag", -2, new com.google.android.gms.ads.internal.client.o(24), false);
        Q = a("measurement.test.double_flag", Double.valueOf(-3.0d), new com.google.android.gms.ads.internal.client.k(i6), false);
        R = a("measurement.experiment.max_ids", 50, new com.google.android.gms.ads.internal.client.k(26), false);
        int i19 = 27;
        S = a("measurement.upload.max_item_scoped_custom_parameters", 27, new com.google.android.gms.ads.internal.client.o(i6), false);
        T = a("measurement.upload.max_event_parameter_value_length", 100, new com.google.android.gms.ads.internal.client.o(26), true);
        U = a("measurement.max_bundles_per_iteration", 100, new com.google.android.gms.ads.internal.client.m(26), false);
        V = a("measurement.sdk.attribution.cache.ttl", 604800000L, new com.google.android.gms.ads.internal.client.m(i19), false);
        W = a("measurement.redaction.app_instance_id.ttl", 7200000L, new com.google.android.gms.ads.internal.client.k(i19), false);
        X = a("measurement.rb.attribution.client.min_ad_services_version", 7, new com.google.android.gms.ads.internal.client.k(28), false);
        Y = a("measurement.dma_consent.max_daily_dcu_realtime_events", 1, new com.google.android.gms.ads.internal.client.o(i19), false);
        Z = a("measurement.rb.attribution.uri_scheme", "https", new com.google.android.gms.ads.internal.client.m(28), false);
        a0 = a("measurement.rb.attribution.uri_authority", "google-analytics.com", new com.google.android.gms.ads.internal.client.k(i7), false);
        b0 = a("measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion", new v(i3), false);
        c0 = a("measurement.session.engagement_interval", 3600000L, new com.google.android.gms.ads.internal.client.o(i7), false);
        d0 = a("measurement.rb.attribution.app_allowlist", "com.labpixies.flood,com.sofascore.results,games.spearmint.triplecrush,com.block.juggle,io.supercent.linkedcubic,com.cdtg.gunsound,com.corestudios.storemanagementidle,com.cdgames.fidget3d,io.supercent.burgeridle,io.supercent.pizzaidle,jp.ne.ibis.ibispaintx.app,com.dencreak.dlcalculator,com.ebay.kleinanzeigen,de.wetteronline.wetterapp,com.game.shape.shift,com.champion.cubes,bubbleshooter.orig,com.wolt.android,com.master.hotelmaster,com.games.bus.arrival,com.playstrom.dop2,com.huuuge.casino.slots,com.ig.spider.fighting,com.jura.coloring.page,com.rikkogame.ragdoll2,com.ludo.king,com.sigma.prank.sound.haircut,com.crazy.block.robo.monster.cliffs.craft,com.fugo.wow,com.maps.locator.gps.gpstracker.phone,com.gamovation.tileclub,com.pronetis.ironball2,com.meesho.supply,pdf.pdfreader.viewer.editor.free,com.dino.race.master,com.ig.moto.racing,ai.photo.enhancer.photoclear,com.duolingo,com.candle.magic_piano,com.free.vpn.super.hotspot.open,sg.bigo.live,com.cdg.tictactoe,com.zhiliaoapp.musically.go,com.wildspike.wormszone,com.mast.status.video.edit,com.vyroai.photoeditorone,com.pujiagames.deeeersimulator,com.superbinogo.jungleboyadventure,com.trustedapp.pdfreaderpdfviewer,com.artimind.aiart.artgenerator.artavatar,de.cellular.ottohybrid,com.zeptolab.cats.google,in.crossy.daily_crossword", new x(i3), false);
        e0 = a("measurement.rb.attribution.user_properties", "_npa,npa", new w(i3), false);
        f0 = a("measurement.rb.attribution.event_params", "value|currency", new w(i18), false);
        g0 = a("measurement.rb.attribution.query_parameters_to_remove", "", new v(i18), false);
        h0 = a("measurement.rb.attribution.max_queue_time", 1209600000L, new v(2), false);
        Boolean bool2 = Boolean.TRUE;
        i0 = a("measurement.config.bundle_for_all_apps_on_backgrounded", bool2, new x(2), false);
        j0 = a("measurement.config.notify_trigger_uris_on_backgrounded", bool2, new w(2), false);
        a("measurement.collection.log_event_and_bundle_v2", bool2, new v(i8), false);
        k0 = a("measurement.quality.checksum", bool, null, false);
        l0 = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, new v(i2), false);
        m0 = a("measurement.audience.refresh_event_count_filters_timestamp", bool, new x(i8), false);
        n0 = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, new x(i2), true);
        o0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, new w(i2), false);
        int i20 = 5;
        p0 = a("measurement.integration.disable_firebase_instance_id", bool, new w(i20), false);
        q0 = a("measurement.collection.service.update_with_analytics_fix", bool, new v(i20), false);
        r0 = a("measurement.service.storage_consent_support_version", 203600, new x(i20), false);
        s0 = a("measurement.service.store_null_safelist", bool2, new x(i11), false);
        t0 = a("measurement.service.store_safelist", bool2, new w(i11), false);
        u0 = a("measurement.session_stitching_token_enabled", bool, new v(i9), false);
        int i21 = 8;
        v0 = a("measurement.sgtm.service", bool2, new v(i21), true);
        w0 = a("measurement.sgtm.preview_mode_enabled", bool2, new x(i9), true);
        x0 = a("measurement.sgtm.app_allowlist", "de.zalando.mobile.internal,de.zalando.mobile.internal.debug,de.zalando.lounge.dev,grit.storytel.app,com.rbc.mobile.android,com.rbc.mobile.android,com.dylvian.mango.activities,com.home24.android,com.home24.android.staging,se.lf.mobile.android,se.lf.mobile.android.beta,se.lf.mobile.android.rc,se.lf.mobile.android.test,se.lf.mobile.android.test.debug,com.boots.flagship.android,com.boots.flagshiproi.android,de.zalando.mobile,com.trivago,com.getyourguide.android,es.mobail.meliarewards,se.nansen.coop.debug,se.nansen.coop,se.coop.coop.qa,com.booking,com.google.firebaseengage,com.mse.mseapp.dev,com.mse.mseapp,pl.eobuwie.eobuwieapp,br.com.eventim.mobile.app.Android,ch.ticketcorner.mobile.app.Android,de.eventim.mobile.app.Android,dk.billetlugen.mobile.app.Android,nl.eventim.mobile.app.Android,com.asos.app,com.blueshieldca.prod,dk.magnetix.tivoliapp,matas.matas.internal,nl.omoda,com.thetrainline,com.simo.androidtest,de.aboutyou.mobile.app,com.hometogo,de.casamundo.casamundomobile,it.casevacanz,eu.coolblue.shop,com.stihl.app,com.indeed.android.jobsearch,com.homeretailgroup.argos.android,com.dylvian.mango.activities.pre,se.nansen.coop.qa", new x(i21), true);
        y0 = a("measurement.sgtm.upload_queue", bool, new w(i21), false);
        int i22 = 9;
        z0 = a("measurement.sgtm.google_signal.enable", bool, new w(i22), false);
        A0 = a("measurement.gmscore_feature_tracking", bool2, new v(i12), false);
        B0 = a("measurement.gmscore_network_migration", bool, new x(i22), false);
        C0 = a("measurement.fix_health_monitor_stack_trace", bool2, new x(i12), true);
        D0 = a("measurement.item_scoped_custom_parameters.client", bool2, new w(i12), true);
        int i23 = 11;
        E0 = a("measurement.item_scoped_custom_parameters.service", bool2, new v(i23), false);
        int i24 = 12;
        F0 = a("measurement.rb.attribution.service", bool2, new v(i24), true);
        G0 = a("measurement.rb.attribution.client2", bool2, new x(i23), true);
        H0 = a("measurement.rb.attribution.uuid_generation", bool2, new x(i24), false);
        I0 = a("measurement.rb.attribution.enable_trigger_redaction", bool2, new w(i24), false);
        a("measurement.rb.attribution.followup1.service", bool, new com.google.android.gms.ads.internal.client.m(i20), false);
        J0 = a("measurement.rb.attribution.retry_disposition", bool, new com.google.android.gms.ads.internal.client.k(i20), false);
        int i25 = 6;
        K0 = a("measurement.rb.attribution.ad_campaign_info", bool, new com.google.android.gms.ads.internal.client.k(i25), false);
        L0 = a("measurement.rb.attribution.improved_retry", bool2, new com.google.android.gms.ads.internal.client.o(i20), true);
        M0 = a("measurement.client.sessions.enable_fix_background_engagement", bool, new com.google.android.gms.ads.internal.client.o(i25), false);
        int i26 = 7;
        N0 = a("measurement.client.sessions.enable_pause_engagement_in_background", bool2, new com.google.android.gms.ads.internal.client.m(i26), false);
        O0 = a("measurement.dma_consent.service_dcu_event2", bool2, new com.google.android.gms.ads.internal.client.k(i26), false);
        P0 = a("measurement.dma_consent.services_database_update_fix", bool2, new com.google.android.gms.ads.internal.client.k(i21), false);
        Q0 = a("measurement.service.deferred_first_open", bool2, new com.google.android.gms.ads.internal.client.o(i26), true);
        R0 = a("measurement.gbraid_campaign.gbraid.client", bool, new com.google.android.gms.ads.internal.client.m(i21), true);
        S0 = a("measurement.gbraid_campaign.gbraid.service", bool, new com.google.android.gms.ads.internal.client.m(i22), true);
        T0 = a("measurement.increase_param_lengths", bool2, new com.google.android.gms.ads.internal.client.k(i22), true);
        int i27 = 10;
        U0 = a("measurement.disable_npa_for_dasher_and_unicorn", bool2, new com.google.android.gms.ads.internal.client.k(i27), false);
        V0 = a("measurement.consent_regional_defaults.service", bool2, new com.google.android.gms.ads.internal.client.o(i22), true);
        W0 = a("measurement.consent_regional_defaults.client2", bool2, new com.google.android.gms.ads.internal.client.o(i27), true);
        X0 = a("measurement.service.consent.pfo_on_fx", bool2, new com.google.android.gms.ads.internal.client.k(i14), false);
        Y0 = a("measurement.service.consent.params_on_fx", bool2, new com.google.android.gms.ads.internal.client.k(i16), false);
        Z0 = a("measurement.service.consent.app_start_fix", bool2, new com.google.android.gms.ads.internal.client.m(21), false);
        a1 = a("measurement.consent.stop_reset_on_storage_denied.client", bool2, new com.google.android.gms.ads.internal.client.m(24), true);
        b1 = a("measurement.consent.stop_reset_on_storage_denied.service", bool2, new com.google.android.gms.ads.internal.client.o(28), true);
        c1 = a("measurement.consent.scrub_audience_data_analytics_consent", bool2, new x(i18), false);
        d1 = a("measurement.consent.fix_first_open_count_from_snapshot", bool2, new v(6), false);
        e1 = a("measurement.fix_engagement_on_reset_analytics_data", bool2, new v(i22), false);
        f1 = a("measurement.rb.attribution.service.bundle_on_backgrounded", bool, new com.google.android.gms.ads.internal.client.m(4), false);
        g1 = a("measurement.rb.attribution.client.bundle_on_backgrounded", bool, new com.google.android.gms.ads.internal.client.o(i21), false);
        int i28 = 11;
        h1 = a("measurement.set_default_event_parameters_propagate_clear.service.dev", bool, new com.google.android.gms.ads.internal.client.k(i28), false);
        i1 = a("measurement.set_default_event_parameters_propagate_clear.client.dev", bool, new com.google.android.gms.ads.internal.client.k(i24), false);
        j1 = a("measurement.set_default_event_parameters_with_backfill.service", bool, new com.google.android.gms.ads.internal.client.o(i28), false);
        k1 = a("measurement.set_default_event_parameters_with_backfill.client.dev", bool, new com.google.android.gms.ads.internal.client.o(i24), false);
        l1 = a("measurement.fix_origin_in_upload_utils.service", bool2, new com.google.android.gms.ads.internal.client.m(i24), false);
        m1 = a("measurement.service.ad_impression.convert_value_to_double", bool2, new com.google.android.gms.ads.internal.client.m(13), false);
    }

    public static a0 a(String str, Object obj, z zVar, boolean z2) {
        a0 a0Var = new a0(str, obj, zVar);
        if (z2) {
            f21622a.add(a0Var);
        }
        return a0Var;
    }
}
