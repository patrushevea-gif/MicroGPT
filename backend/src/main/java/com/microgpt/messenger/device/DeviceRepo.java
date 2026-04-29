package com.microgpt.messenger.device;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;import java.util.Optional;
public interface DeviceRepo extends JpaRepository<Device,Long>{ List<Device> findByUserId(Long userId); Optional<Device> findByDeviceIdAndUserId(String deviceId,Long userId); }
