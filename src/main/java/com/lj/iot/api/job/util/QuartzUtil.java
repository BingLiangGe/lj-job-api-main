package com.lj.iot.api.job.util;

import org.quartz.CronScheduleBuilder;
import org.quartz.ScheduleBuilder;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public final class QuartzUtil {

    public static final String APP_ID = "APP_ID";
    public static final String KEY_OF_SCENE_ID = "SCENE_ID";
    public static final String KEY_OF_SCHEDULE_ID = "SCHEDULE_ID";
    public static final String KEY_OF_CLOCK_ID = "CLOCK_ID";
    public static final String KEY_OF_CANCEL_ORDER_NO = "CANCEL_ORDER_NO";
    public static final String KEY_OF_COMPLETED_ORDER_NO = "COMPLETED_ORDER_NO";
    public static final String KEY_OF_ROOM_15_MIN_SEND_VOICE = "ROOM_15_MIN_SEND_VOICE";
    public static final String KEY_OF_ROOM_5_MIN_SEND_VOICE = "ROOM_5_MIN_SEND_VOICE";
    public static final String KEY_OF_LAST_REMINDER_SEND_VOICE = "LAST_REMINDER_SEND_VOICE";
    public static final String KEY_OF_CLOSE_DEVICES = "CLOSE_DEVICES";
    public static final String KEY_OF_OPEN_DEVICES = "OPEN_DEVICES";
    public static final String KEY_OF_OPEN_CONTINUATION_ORDERS_DEVICES = "OPEN_CONTINUATION_ORDERS_DEVICES";

    public static final String KEY_OF_ORDER_ROOM_SERVICE_JOB = "ORDER_ROOM_SERVICE_JOB";

    public static final byte SUN = 1;
    public static final byte MON = SUN << 1;
    public static final byte TUE = MON << 1;
    public static final byte WED = TUE << 1;
    public static final byte THU = WED << 1;
    public static final byte FRI = THU << 1;
    public static final byte SAT = FRI << 1;

    public static String sceneJobName(String appId,Long sceneId, Long conditionId) {
        return String.format(Locale.getDefault(), "JOB:SCENE:%s:%d:%d",appId, sceneId, conditionId);
    }

    public static String sceneTriggerName(String appId,Long sceneId, Long conditionId) {
        return String.format(Locale.getDefault(), "TRIGGER:SCENE:%s:%d:%d",appId, sceneId, conditionId);
    }

    public static String sceneGroupName(String appId,Long sceneId) {
        return String.format(Locale.getDefault(), "GROUP:SCENE:%s:%d",appId, sceneId);
    }

    public static String scheduleGroupName(String appId ,String deviceId) {
        return String.format(Locale.getDefault(), "GROUP:SCHEDULE:%s:%s", appId,deviceId);
    }

    public static String clockGroupName(String appId ,String deviceId) {
        return String.format(Locale.getDefault(), "GROUP:CLOCK:%s:%s", appId,deviceId);
    }

    public static String scheduleJobName(String appId ,Long scheduleId, String deviceId) {
        return String.format(Locale.getDefault(), "JOB:SCHEDULE:%s:%s:%s",appId, deviceId, scheduleId);
    }

    public static String clockJobName(String appId ,Long scheduleId, String deviceId) {
        return String.format(Locale.getDefault(), "JOB:CLOCK:%s:%s:%d", appId,deviceId, scheduleId);
    }

    public static String scheduleTriggerName(String appId ,Long scheduleId, String deviceId) {
        return String.format(Locale.getDefault(), "TRIGGER:SCHEDULE:%s:%s:%d", appId ,deviceId, scheduleId);
    }

    public static String clockTriggerName(String appId ,Long scheduleId, String deviceId) {
        return String.format(Locale.getDefault(), "TRIGGER:CLOCK:%s:%s:%d",appId , deviceId, scheduleId);
    }

    public static String hwCancelOrderJobName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "JOB:CANCELORDER:%s:%s:%s",appId, orderNo, scheduleId);
    }

    public static String hwCancelOrderTriggerName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "TRIGGER:CANCELORDER:%s:%s:%s",appId , orderNo, scheduleId);
    }

    public static String hwCancelOrderGroupName(String appId ,String orderNo) {
        return String.format(Locale.getDefault(), "GROUP:CANCELORDER:%s:%s", appId,orderNo);
    }

    public static String hwCompletedHotelOrderJobName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "JOB:HWCOMPLETEDHOTELORDER:%s:%s:%s",appId, orderNo, scheduleId);
    }

    public static String hwCompletedHotelOrderTriggerName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "TRIGGER:HWCOMPLETEDHOTELORDER:%s:%s:%s", appId,orderNo, scheduleId);
    }

    public static String hwCompletedHotelOrderGroupName(String appId ,String orderNo) {
        return String.format(Locale.getDefault(), "GROUP:HWCOMPLETEDHOTELORDER:%s:%s", appId,orderNo);
    }

    public static String hwRoom15MinSendVoiceJobName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "JOB:HWROOM15MINSENDVOICE:%s:%s:%s", appId,orderNo, scheduleId);
    }

    public static String hwRoom15MinSendVoiceTriggerName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "TRIGGER:HWROOM15MINSENDVOICE:%s:%s:%s", appId,orderNo, scheduleId);
    }

    public static String hwRoom15MinSendVoiceGroupName(String appId ,String orderNo) {
        return String.format(Locale.getDefault(), "GROUP:HWROOM15MINSENDVOICE:%s:%s", appId,orderNo);
    }


    public static String hwRoom5MinSendVoiceJobName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "JOB:HWROOM5MINSENDVOICE:%s:%s:%s",appId, orderNo, scheduleId);
    }

    public static String hwRoom5MinSendVoiceTriggerName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "TRIGGER:HWROOM5MINSENDVOICE:%s:%s:%s",appId, orderNo, scheduleId);
    }

    public static String hwRoom5MinSendVoiceGroupName(String appId ,String orderNo) {
        return String.format(Locale.getDefault(), "GROUP:HWROOM5MINSENDVOICE:%s:%s", appId,orderNo);
    }

    public static String lastReminderSendVoiceJobName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "JOB:LASTREMINDERSENDVOICE:%s:%s:%s", appId,orderNo, scheduleId);
    }

    public static String lastReminderSendVoiceTriggerName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "TRIGGER:LASTREMINDERSENDVOICE:%s:%s:%s",appId, orderNo, scheduleId);
    }

    public static String lastReminderSendVoiceGroupName(String appId ,String orderNo) {
        return String.format(Locale.getDefault(), "GROUP:LASTREMINDERSENDVOICE:%s:%s",appId, orderNo);
    }

    public static String closeDevicesJobName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "JOB:CLOSEDEVICES:%s:%s:%s",appId, orderNo, scheduleId);
    }

    public static String closeDevicesTriggerName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "TRIGGER:CLOSEDEVICES:%s:%s:%s",appId, orderNo, scheduleId);
    }

    public static String closeDevicesGroupName(String appId ,String orderNo) {
        return String.format(Locale.getDefault(), "GROUP:CLOSEDEVICES:%s:%s", appId,orderNo);
    }

    public static String openDevicesJobName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "JOB:OPENDEVICES:%s:%s:%s", appId,orderNo, scheduleId);
    }

    public static String openDevicesTriggerName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "TRIGGER:OPENDEVICES:%s:%s:%s",appId, orderNo, scheduleId);
    }

    public static String openDevicesGroupName(String appId ,String orderNo) {
        return String.format(Locale.getDefault(), "GROUP:OPENDEVICES:%s:%s",appId, orderNo);
    }

    public static String openContinuationOrdersDevicesJobName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "JOB:OPENCONTINUATIONORDERSDEVICES:%s:%s:%s", appId,orderNo, scheduleId);
    }

    public static String openContinuationOrdersDevicesTriggerName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "TRIGGER:OPENCONTINUATIONORDERSDEVICES:%s:%s:%s", appId,orderNo, scheduleId);
    }

    public static String openContinuationOrdersDevicesGroupName(String appId ,String orderNo) {
        return String.format(Locale.getDefault(), "GROUP:OPENCONTINUATIONORDERSDEVICES:%s:%s",appId, orderNo);
    }

    public static String createRoomServiceJobName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "JOB:ORDERROOMSERVICE:%s:%s:%s", appId,orderNo, scheduleId);
    }

    public static String createRoomServiceTriggerName(String appId ,String orderNo, String scheduleId) {
        return String.format(Locale.getDefault(), "TRIGGER:ORDERROOMSERVICE:%s:%s:%s",appId, orderNo, scheduleId);
    }

    public static String createRoomServiceGroupName(String appId ,String orderNo) {
        return String.format(Locale.getDefault(), "GROUP:ORDERROOMSERVICE:%s:%s", appId,orderNo);
    }

    private static String daysOfTheWeek(List<Integer> daysOfWeek) {
        return daysOfWeek.stream()
                .filter(it -> it >= SUN && it <= SAT)
                .distinct()
                .sorted()
                .map(String::valueOf)
                .collect(Collectors.joining(","));
    }

    private static String cronExpression(List<Integer> daysOfWeek, int hour, int minus) {
        final String days = daysOfTheWeek(daysOfWeek);
        return "0 " + minus + " " + hour + " ? * " + days;
    }

    private static String cronExpression(int year, int month, int dayOfMonth, int hour, int minus) {
        return "0 " + minus + " " + hour + " " + dayOfMonth + " " + month + " ? " + year;
    }

    public static ScheduleBuilder<?> scheduleBuilder(List<Integer> daysOfWeek, int year, int month, int day, int hour, int minus) {
        if (CollectionUtils.isEmpty(daysOfWeek)) {
            return CronScheduleBuilder.cronSchedule(cronExpression(year, month, day, hour, minus))
                    .withMisfireHandlingInstructionDoNothing();
        } else {
            return CronScheduleBuilder.cronSchedule(cronExpression(daysOfWeek, hour, minus))
                    .withMisfireHandlingInstructionDoNothing();
        }
    }
}
