USE yatramitra_db;

INSERT INTO festival_info (title, start_date, end_date, primary_location, official_reference, description)
VALUES (
  'Andhra Pradesh Godavari Adi Pushkaralu 2027',
  '2027-06-26',
  '2027-07-07',
  'Rajamahendravaram & Kovvur, Andhra Pradesh',
  'East Godavari District Administration & Rajamahendravaram Municipal Corporation',
  '12-day sacred river festival celebrated once every 12 years when Brihaspati enters Simha Rasi.'
);

INSERT INTO ghats (name, location, latitude, longitude, bathing_access_status, crowd_level, estimated_wait_minutes, medical_camp_info, accessibility_info, facilities_csv, is_demo_data) VALUES
('Pushkar Ghat', 'Main Riverfront, Head Water Works Rd, Rajamahendravaram', 17.005200, 81.766500, 'PENDING_OFFICIAL_CONFIRMATION_DEMO', 'HIGH', 35, 'First-Aid & Oxygen Camp (Demo)', 'Dedicated Elderly Queue, Wheelchair Ramp', 'Drinking Water,Changing Rooms,Medical Camp,Police Help Desk,Toilets', TRUE),
('Gowthami Ghat', 'Gowthami Ghat Rd, near ISKCON Temple, Rajamahendravaram', 17.000500, 81.771200, 'PENDING_OFFICIAL_CONFIRMATION_DEMO', 'MODERATE', 15, 'Mobile Medical Unit (Demo)', 'Wide Steps, Shaded Waiting Area', 'Drinking Water,Food Distribution,Toilets,Parking,Rest Area', TRUE),
('Kotilingala Ghat', 'Kotilingala Revu, Seethampet Riverfront, Rajamahendravaram', 17.011000, 81.763500, 'PENDING_OFFICIAL_CONFIRMATION_DEMO', 'LOW', 5, 'Primary First-Aid Booth (Demo)', 'Gentle Riverbank Slope, Volunteer Assistance', 'Drinking Water,Toilets,Help Desk,Rest Area', TRUE),
('Dowleswaram Ghat', 'Near Dowleswaram Barrage, South Rajamahendravaram', 16.971100, 81.782600, 'PENDING_OFFICIAL_CONFIRMATION_DEMO', 'LOW', 5, 'Ambulance Point Nearby (Demo)', 'Vehicle Drop-off Near Approach Road', 'Drinking Water,Parking,Food Distribution,Police Outpost', TRUE),
('Kovvur Ghat (West Bank)', 'Kovvur Riverbank, Across Godavari Bridge', 17.012600, 81.727400, 'PENDING_OFFICIAL_CONFIRMATION_DEMO', 'MODERATE', 12, 'Kovvur Medical Camp (Demo)', 'Step Access & Shuttle Drop', 'Drinking Water,Toilets,Help Desk,Accommodation', TRUE);

INSERT INTO transport_locations (name, transport_type, address, latitude, longitude) VALUES
('Rajamahendravaram Railway Station', 'RAILWAY', 'Station Road, Rajamahendravaram', 16.984150, 81.783650),
('Kotipalli Bus Stand', 'BUS', 'Paul Chowk, Rajamahendravaram', 16.996500, 81.778500),
('Sector-A Pilgrim Parking Yard', 'PARKING', 'Dowleswaram Approach Road', 16.976500, 81.785000);
