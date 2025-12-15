-- Table pour les triggers des dossiers auto-crees
-- Quand un mail avec le mot "dossier" est ajoute a la base, un dossier est cree automatiquement

DELIMITER //

CREATE TRIGGER after_inbox_insert
AFTER INSERT ON inbox
FOR EACH ROW
BEGIN
    IF NEW.content LIKE '%dossier%' THEN
        INSERT INTO folders (mail_id, mail_type, folder_name)
        VALUES (NEW.id, 'inbox', CONCAT('dossier_', NEW.id));
    END IF;
END //

CREATE TRIGGER after_outbox_insert
AFTER INSERT ON outbox
FOR EACH ROW
BEGIN
    IF NEW.content LIKE '%dossier%' THEN
        INSERT INTO folders (mail_id, mail_type, folder_name)
        VALUES (NEW.id, 'outbox', CONCAT('dossier_', NEW.id));
    END IF;
END //

DELIMITER ;
